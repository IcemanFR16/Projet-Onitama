package onitama.modele;

/**
 * Représente le plateau de jeu 5x5 d'Onitama.
 * Ligne 0 : camp du Joueur 2 (Temple en [0][2]).
 * Ligne 4 : camp du Joueur 1 (Temple en [4][2]).
 */
public class Plateau {

    public static final int TAILLE = 5;
    private final Pion[][] cases;

    public Plateau() {
        this.cases = new Pion[TAILLE][TAILLE];
    }

    /**
     * Place les 5 pions initiaux de chaque joueur sur leur ligne de départ.
     */
    public void initialiserPions(Joueur joueur1, Joueur joueur2) {
        for (int col = 0; col < TAILLE; col++) {
            boolean estCaseTemple = (col == 2);
            cases[0][col] = new Pion(joueur2, estCaseTemple);
            cases[4][col] = new Pion(joueur1, estCaseTemple);
        }
    }

    public Pion getPion(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne)) {
            return null;
        }
        return cases[ligne][colonne];
    }

    public void setPion(int ligne, int colonne, Pion pion) {
        if (estDansPlateau(ligne, colonne)) {
            cases[ligne][colonne] = pion;
        }
    }

    public void deplacerPion(int ligneDepart, int colDepart, int ligneArrivee, int colArrivee) {
        Pion pionDeplace = getPion(ligneDepart, colDepart);
        setPion(ligneArrivee, colArrivee, pionDeplace);
        setPion(ligneDepart, colDepart, null);
    }

    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < TAILLE && colonne >= 0 && colonne < TAILLE;
    }

    public void afficherConsole() {
        System.out.println("    0   1   2   3   4");
        System.out.println("  +---+---+---+---+---+");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < TAILLE; j++) {
                Pion p = cases[i][j];
                System.out.print((p == null ? " . " : " " + p + "") + "|");
            }
            System.out.println("\n  +---+---+---+---+---+");
        }
    }
}