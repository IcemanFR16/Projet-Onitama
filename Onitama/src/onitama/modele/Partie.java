package onitama.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Orchestre le déroulement d'une partie d'Onitama :
 * distribution des cartes, calcul des coups valides, exécution des tours
 * et détection de la victoire.
 */
public class Partie {

    private final Plateau plateau;
    private final Joueur joueur1; // Bas du plateau (Bleu)
    private final Joueur joueur2; // Haut du plateau (Rouge)
    private Joueur joueurActif;
    private Carte carteNeutre;
    private Joueur vainqueur;

    public Partie(String nomJoueur1, String nomJoueur2) {
        this.plateau = new Plateau();
        this.joueur1 = new Joueur(nomJoueur1, 1, "Bleu");
        this.joueur2 = new Joueur(nomJoueur2, 2, "Rouge");
        this.vainqueur = null;

        plateau.initialiserPions(joueur1, joueur2);
        distribuerCartes();
    }

    /**
     * Tire 5 cartes aléatoires parmi les 16 du catalogue :
     * 2 pour chaque joueur et 1 carte neutre qui détermine le premier joueur.
     */
    private void distribuerCartes() {
        Carte[] toutesLesCartes = CatalogueCartes.creerToutesLesCartes();
        List<Carte> paquet = new ArrayList<>();
        Collections.addAll(paquet, toutesLesCartes);
        Collections.shuffle(paquet);

        joueur1.setCarteMain(0, paquet.get(0));
        joueur1.setCarteMain(1, paquet.get(1));
        joueur2.setCarteMain(0, paquet.get(2));
        joueur2.setCarteMain(1, paquet.get(3));
        this.carteNeutre = paquet.get(4);

        // Règle officielle : la couleur de la carte neutre désigne qui commence
        if (carteNeutre.getCouleur().equalsIgnoreCase(joueur2.getCouleur())) {
            this.joueurActif = joueur2;
        } else {
            this.joueurActif = joueur1;
        }
    }

    /**
     * Calcule une matrice boolean[5][5] indiquant toutes les cases où le pion
     * situé en (ligneDepart, colDepart) peut aller avec la carte donnée.
     */
    public boolean[][] getCasesAccessibles(int ligneDepart, int colDepart, Carte carte) {
        boolean[][] accessibles = new boolean[Plateau.TAILLE][Plateau.TAILLE];
        Pion pionSelectionne = plateau.getPion(ligneDepart, colDepart);

        // Vérifie qu'il y a bien un pion appartenant au joueur actif sur la case de départ
        if (pionSelectionne == null || pionSelectionne.getProprietaire() != joueurActif) {
            return accessibles;
        }

        // Sens de lecture de la carte : +1 pour J1 (monte), -1 pour J2 (descend, symétrie 180°)
        int sens = (joueurActif == joueur1) ? 1 : -1;

        for (int i = 0; i < Plateau.TAILLE; i++) {
            for (int j = 0; j < Plateau.TAILLE; j++) {
                if (carte.estDeplacementValide(i, j)) {
                    int ligneArrivee = ligneDepart + sens * (i - 2);
                    int colArrivee = colDepart + sens * (j - 2);

                    if (plateau.estDansPlateau(ligneArrivee, colArrivee)) {
                        Pion pionCible = plateau.getPion(ligneArrivee, colArrivee);
                        // Case libre ou occupée par un pion adverse
                        if (pionCible == null || pionCible.getProprietaire() != joueurActif) {
                            accessibles[ligneArrivee][colArrivee] = true;
                        }
                    }
                }
            }
        }
        return accessibles;
    }

    /**
     * Vérifie si le joueur actif possède au moins un déplacement valide
     * avec l'une de ses deux cartes.
     */
    public boolean joueurActifPeutBouger() {
        Carte[] main = joueurActif.getMain();
        for (int c = 0; c < 2; c++) {
            for (int l = 0; l < Plateau.TAILLE; l++) {
                for (int col = 0; col < Plateau.TAILLE; col++) {
                    Pion p = plateau.getPion(l, col);
                    if (p != null && p.getProprietaire() == joueurActif) {
                        boolean[][] acc = getCasesAccessibles(l, col, main[c]);
                        for (int i = 0; i < Plateau.TAILLE; i++) {
                            for (int j = 0; j < Plateau.TAILLE; j++) {
                                if (acc[i][j]) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Permet au joueur bloqué d'échanger une carte avec la carte neutre
     * sans déplacer de pion, puis passe le tour.
     */
    public boolean passerTour(int indexCarte) {
        if (vainqueur != null || joueurActifPeutBouger() || (indexCarte != 0 && indexCarte != 1)) {
            return false;
        }
        echangerCarteAvecNeutre(indexCarte);
        changerJoueurActif();
        return true;
    }

    /**
     * Tente de jouer un coup complet : déplacement, capture éventuelle,
     * vérification de victoire, échange de cartes et changement de tour.
     *
     * @return true si le coup est valide et a été exécuté, false sinon
     */
    public boolean jouerCoup(int ligneDepart, int colDepart, int ligneArrivee, int colArrivee, int indexCarte) {
        if (vainqueur != null || (indexCarte != 0 && indexCarte != 1)) {
            return false;
        }

        Carte carteJouee = joueurActif.getMain()[indexCarte];
        boolean[][] accessibles = getCasesAccessibles(ligneDepart, colDepart, carteJouee);

        if (!plateau.estDansPlateau(ligneArrivee, colArrivee) || !accessibles[ligneArrivee][colArrivee]) {
            return false;
        }

        Pion pionDeplace = plateau.getPion(ligneDepart, colDepart);
        Pion pionCible = plateau.getPion(ligneArrivee, colArrivee);

        // 1. Vérifier victoire par capture du Maître adverse (Voie de la Pierre)
        if (pionCible != null && pionCible.estMaitre()) {
            vainqueur = joueurActif;
        }

        // 2. Exécuter le déplacement
        plateau.deplacerPion(ligneDepart, colDepart, ligneArrivee, colArrivee);

        // 3. Vérifier victoire par atteinte du Temple adverse (Voie du Ruisseau)
        if (pionDeplace.estMaitre()) {
            boolean atteintTempleJ2 = (joueurActif == joueur1 && ligneArrivee == 0 && colArrivee == 2);
            boolean atteintTempleJ1 = (joueurActif == joueur2 && ligneArrivee == 4 && colArrivee == 2);
            if (atteintTempleJ2 || atteintTempleJ1) {
                vainqueur = joueurActif;
            }
        }

        // 4. Échanger la carte jouée avec la carte neutre
        echangerCarteAvecNeutre(indexCarte);

        // 5. Passer au joueur suivant si la partie continue
        if (vainqueur == null) {
            changerJoueurActif();
        }

        return true;
    }

    /**
     * Échange une carte de la main du joueur actif avec la carte neutre.
     */
    public void echangerCarteAvecNeutre(int indexCarte) {
        Carte ancienneCarteNeutre = this.carteNeutre;
        this.carteNeutre = joueurActif.getMain()[indexCarte];
        joueurActif.setCarteMain(indexCarte, ancienneCarteNeutre);
    }

    public void changerJoueurActif() {
        joueurActif = (joueurActif == joueur1) ? joueur2 : joueur1;
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public Joueur getJoueur1() {
        return joueur1;
    }

    public Joueur getJoueur2() {
        return joueur2;
    }

    public Joueur getJoueurActif() {
        return joueurActif;
    }

    public Carte getCarteNeutre() {
        return carteNeutre;
    }

    public Joueur getVainqueur() {
        return vainqueur;
    }

    public boolean estTerminee() {
        return vainqueur != null;
    }
}