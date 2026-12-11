package onitama.ihm;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import onitama.modele.Carte;
import onitama.modele.Joueur;
import onitama.modele.Partie;
import onitama.modele.Pion;
import onitama.modele.Plateau;

/**
 * Fenêtre principale de l'interface graphique du jeu Onitama.
 * Gère l'affichage du plateau, des cartes, les clics de sélection
 * et le déroulement complet de la partie.
 */
public class Fenetrejeu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Fenetrejeu.class.getName());

    private Partie partie;

    // Grilles de boutons créées dynamiquement dans les JPanels NetBeans
    private final JButton[][] boutonsPlateau = new JButton[5][5];
    private final JButton[][] grilleCarteJ1G = new JButton[5][5];
    private final JButton[][] grilleCarteJ1D = new JButton[5][5];
    private final JButton[][] grilleCarteJ2G = new JButton[5][5];
    private final JButton[][] grilleCarteJ2D = new JButton[5][5];
    private final JButton[][] grilleCarteNeutre = new JButton[5][5];

    // État de la sélection en cours du joueur
    private int indexCarteSelectionnee = -1; // 0 = carte gauche, 1 = carte droite
    private int lignePionSelectionne = -1;
    private int colonnePionSelectionne = -1;

    public Fenetrejeu() {
        initComponents();
        initialiserGrillesGraphiques();
        demarrerNouvellePartie();
    }

    /**
     * Initialise les grilles de boutons 5x5 pour le plateau et les 5 cartes.
     */
    private void initialiserGrillesGraphiques() {
        // 1. Plateau central 5x5
        Plateau.setLayout(new GridLayout(5, 5));
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JButton btn = new JButton();
                btn.setFocusPainted(false);
                final int ligne = i;
                final int colonne = j;
                btn.addActionListener(e -> gererClicPlateau(ligne, colonne));
                boutonsPlateau[i][j] = btn;
                Plateau.add(btn);
            }
        }

        // 2. Mini-grilles 5x5 des 5 cartes
        creerMiniGrilleCarte(CarteJ1Gauche, grilleCarteJ1G, 1, 0);
        creerMiniGrilleCarte(CarteJ1Droite, grilleCarteJ1D, 1, 1);
        creerMiniGrilleCarte(CarteJ2Gauche, grilleCarteJ2G, 2, 0);
        creerMiniGrilleCarte(CarteJ2Droite, grilleCarteJ2D, 2, 1);
        creerMiniGrilleCarte(CarteNeutre, grilleCarteNeutre, 0, -1);
    }

    /**
     * Remplit un JPanel de carte avec une grille 5x5 de boutons et attache le clic de sélection.
     */
    private void creerMiniGrilleCarte(javax.swing.JPanel panel, JButton[][] grille, int numJoueur, int indexCarte) {
        panel.setLayout(new GridLayout(5, 5));
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JButton btn = new JButton();
                btn.setEnabled(indexCarte != -1); // La carte neutre n'est pas cliquable
                btn.setFocusPainted(false);
                if (indexCarte != -1) {
                    btn.addActionListener(e -> gererClicCarte(numJoueur, indexCarte));
                }
                grille[i][j] = btn;
                panel.add(btn);
            }
        }
    }

    /**
     * Lance ou relance une partie complète.
     */
    private void demarrerNouvellePartie() {
        partie = new Partie("Joueur 1 (Bleu)", "Joueur 2 (Rouge)");
        reinitialiserSelection();
        rafraichirInterface();
    }

    private void reinitialiserSelection() {
        indexCarteSelectionnee = -1;
        lignePionSelectionne = -1;
        colonnePionSelectionne = -1;
    }

    /**
     * Gère le clic sur l'une des cartes d'un joueur.
     */
    private void gererClicCarte(int numJoueur, int indexCarte) {
        if (partie.estTerminee()) {
            return;
        }
        if (partie.getJoueurActif().getNumero() != numJoueur) {
            return; // Ce n'est pas le tour de ce joueur
        }

        // Si le joueur est bloqué (aucun déplacement possible avec ses 2 cartes),
        // cliquer sur une carte l'échange directement avec la carte neutre.
        if (!partie.joueurActifPeutBouger()) {
            int choix = JOptionPane.showConfirmDialog(
                    this,
                    "Aucun déplacement possible ! Échanger cette carte avec la carte neutre ?",
                    "Passer le tour",
                    JOptionPane.YES_NO_OPTION);
            if (choix == JOptionPane.YES_OPTION) {
                partie.passerTour(indexCarte);
                reinitialiserSelection();
                rafraichirInterface();
            }
            return;
        }

        indexCarteSelectionnee = indexCarte;
        rafraichirInterface();
    }

    /**
     * Gère le clic sur une case du plateau 5x5 :
     * sélection d'un pion allié ou déplacement vers une case autorisée.
     */
    private void gererClicPlateau(int ligne, int colonne) {
        if (partie.estTerminee()) {
            return;
        }

        Pion pionClique = partie.getPlateau().getPion(ligne, colonne);
        Joueur actif = partie.getJoueurActif();

        // Cas 1 : le joueur clique sur l'un de ses propres pions -> sélection du pion
        if (pionClique != null && pionClique.getProprietaire() == actif) {
            lignePionSelectionne = ligne;
            colonnePionSelectionne = colonne;
            rafraichirInterface();
            return;
        }

        // Cas 2 : un pion et une carte sont sélectionnés -> tentative de déplacement
        if (lignePionSelectionne != -1 && indexCarteSelectionnee != -1) {
            boolean coupReussi = partie.jouerCoup(
                    lignePionSelectionne,
                    colonnePionSelectionne,
                    ligne,
                    colonne,
                    indexCarteSelectionnee
            );

            if (coupReussi) {
                reinitialiserSelection();
                rafraichirInterface();

                if (partie.estTerminee()) {
                    int rejouer = JOptionPane.showConfirmDialog(
                            this,
                            "Victoire de " + partie.getVainqueur().getNom() + " !\nVoulez-vous rejouer ?",
                            "Fin de partie",
                            JOptionPane.YES_NO_OPTION);
                    if (rejouer == JOptionPane.YES_OPTION) {
                        demarrerNouvellePartie();
                    }
                }
            }
        }
    }

    /**
     * Met à jour l'ensemble de l'affichage : plateau, surbrillance des coups possibles,
     * cartes des deux joueurs, carte neutre et indicateur de tour.
     */
    private void rafraichirInterface() {
        Joueur actif = partie.getJoueurActif();
        InfoTour.setText("Tour de : " + actif.getNom());

        // Calcul des cases accessibles si un pion et une carte sont sélectionnés
        boolean[][] accessibles = null;
        if (lignePionSelectionne != -1 && indexCarteSelectionnee != -1) {
            Carte carteChoisie = actif.getMain()[indexCarteSelectionnee];
            accessibles = partie.getCasesAccessibles(lignePionSelectionne, colonnePionSelectionne, carteChoisie);
        }

        // Mise à jour des 25 cases du plateau
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JButton btn = boutonsPlateau[i][j];
                Pion pion = partie.getPlateau().getPion(i, j);

                // Texte et couleur du pion
                if (pion == null) {
                    btn.setText("");
                } else {
                    btn.setText(pion.estMaitre() ? "MAÎTRE" : "Pion");
                    btn.setForeground(pion.getProprietaire().getNumero() == 1 ? new Color(0, 70, 180) : new Color(180, 20, 20));
                }

                // Couleur de fond de la case (temples, sélection, coups possibles)
                if (i == lignePionSelectionne && j == colonnePionSelectionne) {
                    btn.setBackground(new Color(255, 235, 130)); // Pion sélectionné (jaune)
                } else if (accessibles != null && accessibles[i][j]) {
                    btn.setBackground(new Color(140, 240, 150)); // Case accessible (vert clair)
                } else if ((i == 0 && j == 2) || (i == 4 && j == 2)) {
                    btn.setBackground(new Color(220, 220, 235)); // Cases Temples
                } else {
                    btn.setBackground(Color.WHITE);
                }
            }
        }

        // Mise à jour visuelle des 5 cartes
        Carte[] mainJ1 = partie.getJoueur1().getMain();
        Carte[] mainJ2 = partie.getJoueur2().getMain();

        afficherCarteSurGrille(mainJ1[0], grilleCarteJ1G, false);
        afficherCarteSurGrille(mainJ1[1], grilleCarteJ1D, false);
        afficherCarteSurGrille(mainJ2[0], grilleCarteJ2G, true);  // Joueur 2 en haut : vue tournée à 180°
        afficherCarteSurGrille(mainJ2[1], grilleCarteJ2D, true);
        afficherCarteSurGrille(partie.getCarteNeutre(), grilleCarteNeutre, false);

        // Bordure de sélection autour de la carte active
        CarteJ1Gauche.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        (actif == partie.getJoueur1() && indexCarteSelectionnee == 0) ? Color.GREEN : Color.GRAY, 3),
                mainJ1[0].getNom()));
        CarteJ1Droite.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        (actif == partie.getJoueur1() && indexCarteSelectionnee == 1) ? Color.GREEN : Color.GRAY, 3),
                mainJ1[1].getNom()));
        CarteJ2Gauche.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        (actif == partie.getJoueur2() && indexCarteSelectionnee == 0) ? Color.GREEN : Color.GRAY, 3),
                mainJ2[0].getNom()));
        CarteJ2Droite.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        (actif == partie.getJoueur2() && indexCarteSelectionnee == 1) ? Color.GREEN : Color.GRAY, 3),
                mainJ2[1].getNom()));
        CarteNeutre.setBorder(BorderFactory.createTitledBorder("Neutre : " + partie.getCarteNeutre().getNom()));
    }

    /**
     * Dessine la matrice 5x5 d'une carte sur sa grille de boutons.
     * Si inverserVue est vrai (Joueur 2 en haut), affiche la carte tournée à 180°.
     */
    private void afficherCarteSurGrille(Carte carte, JButton[][] grille, boolean inverserVue) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                int ligneCarte = inverserVue ? (4 - i) : i;
                int colCarte = inverserVue ? (4 - j) : j;
                JButton btn = grille[i][j];

                if (ligneCarte == 2 && colCarte == 2) {
                    btn.setBackground(Color.DARK_GRAY);
                } else if (carte.estDeplacementValide(ligneCarte, colCarte)) {
                    btn.setBackground(new Color(100, 180, 255));
                } else {
                    btn.setBackground(Color.WHITE);
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Plateau = new javax.swing.JPanel();
        CarteJ2Droite = new javax.swing.JPanel();
        CarteJ1Gauche = new javax.swing.JPanel();
        CarteJ1Droite = new javax.swing.JPanel();
        CarteJ2Gauche = new javax.swing.JPanel();
        CarteNeutre = new javax.swing.JPanel();
        InfoTour = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Plateau.setBackground(new java.awt.Color(255, 255, 255));
        Plateau.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout PlateauLayout = new javax.swing.GroupLayout(Plateau);
        Plateau.setLayout(PlateauLayout);
        PlateauLayout.setHorizontalGroup(
            PlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 398, Short.MAX_VALUE)
        );
        PlateauLayout.setVerticalGroup(
            PlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 385, Short.MAX_VALUE)
        );

        CarteJ2Droite.setBackground(new java.awt.Color(255, 255, 255));
        CarteJ2Droite.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout CarteJ2DroiteLayout = new javax.swing.GroupLayout(CarteJ2Droite);
        CarteJ2Droite.setLayout(CarteJ2DroiteLayout);
        CarteJ2DroiteLayout.setHorizontalGroup(
            CarteJ2DroiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        CarteJ2DroiteLayout.setVerticalGroup(
            CarteJ2DroiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        CarteJ1Gauche.setBackground(new java.awt.Color(255, 255, 255));
        CarteJ1Gauche.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout CarteJ1GaucheLayout = new javax.swing.GroupLayout(CarteJ1Gauche);
        CarteJ1Gauche.setLayout(CarteJ1GaucheLayout);
        CarteJ1GaucheLayout.setHorizontalGroup(
            CarteJ1GaucheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        CarteJ1GaucheLayout.setVerticalGroup(
            CarteJ1GaucheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        CarteJ1Droite.setBackground(new java.awt.Color(255, 255, 255));
        CarteJ1Droite.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout CarteJ1DroiteLayout = new javax.swing.GroupLayout(CarteJ1Droite);
        CarteJ1Droite.setLayout(CarteJ1DroiteLayout);
        CarteJ1DroiteLayout.setHorizontalGroup(
            CarteJ1DroiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        CarteJ1DroiteLayout.setVerticalGroup(
            CarteJ1DroiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        CarteJ2Gauche.setBackground(new java.awt.Color(255, 255, 255));
        CarteJ2Gauche.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout CarteJ2GaucheLayout = new javax.swing.GroupLayout(CarteJ2Gauche);
        CarteJ2Gauche.setLayout(CarteJ2GaucheLayout);
        CarteJ2GaucheLayout.setHorizontalGroup(
            CarteJ2GaucheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        CarteJ2GaucheLayout.setVerticalGroup(
            CarteJ2GaucheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        CarteNeutre.setBackground(new java.awt.Color(255, 255, 255));
        CarteNeutre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout CarteNeutreLayout = new javax.swing.GroupLayout(CarteNeutre);
        CarteNeutre.setLayout(CarteNeutreLayout);
        CarteNeutreLayout.setHorizontalGroup(
            CarteNeutreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        CarteNeutreLayout.setVerticalGroup(
            CarteNeutreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        InfoTour.setText("Tour de : ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(202, 202, 202)
                .addComponent(CarteJ2Gauche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(108, 108, 108)
                .addComponent(CarteJ2Droite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(160, 160, 160)
                        .addComponent(Plateau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(201, 201, 201)
                        .addComponent(CarteJ1Gauche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(110, 110, 110)
                        .addComponent(CarteJ1Droite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(CarteNeutre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(InfoTour, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(CarteJ2Droite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CarteJ2Gauche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Plateau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(InfoTour, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(CarteNeutre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(CarteJ1Gauche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CarteJ1Droite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new Fenetrejeu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel CarteJ1Droite;
    private javax.swing.JPanel CarteJ1Gauche;
    private javax.swing.JPanel CarteJ2Droite;
    private javax.swing.JPanel CarteJ2Gauche;
    private javax.swing.JPanel CarteNeutre;
    private javax.swing.JLabel InfoTour;
    private javax.swing.JPanel Plateau;
    // End of variables declaration//GEN-END:variables
}