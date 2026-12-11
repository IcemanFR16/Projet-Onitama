
package onitama.ihm;

import onitama.modele.*;

import javax.swing.*;
import java.awt.*;

public class FenetreJeu extends JFrame {

    private Partie partie;

    private int index = -1;
    private int ligne = -1;
    private int colonne = -1;

    private final CelluleGraphique[][] cases =
            new CelluleGraphique[5][5];

    // mains[0] = Rouge ; mains[1] = Bleu
    private final CarteGraphique[][] mains =
            new CarteGraphique[2][2];

    private final CarteGraphique attente = new CarteGraphique();

    private final JPanel zonePlateau = new JPanel();
    private final JPanel zoneBleue = new JPanel();
    private final JPanel zoneRouge = new JPanel();
    private final JPanel zoneAttente = new JPanel();

    private final JTextField nomRouge = new JTextField("Alice", 10);
    private final JTextField nomBleu = new JTextField("Bilal", 10);

    private final JButton btnDemarrer = new JButton("Démarrer");
    private final JButton btnAnnuler = new JButton("Annuler le choix");
    private final JButton btnPasser = new JButton("Passer et échanger");

    private final JLabel lblTour = new JLabel("Bienvenue sur Onitama");
    private final JLabel lblMessage =
            new JLabel("Saisissez les noms des joueurs.");

    public FenetreJeu() {

        setTitle("Onitama");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        construireInterface();
        construireBoutons();

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void construireInterface() {

        setLayout(new BorderLayout(10, 10));

        zonePlateau.setPreferredSize(new Dimension(432, 432));

        JPanel centre = new JPanel(new BorderLayout(5, 5));

        centre.add(zoneBleue, BorderLayout.NORTH);
        centre.add(zonePlateau, BorderLayout.CENTER);
        centre.add(zoneRouge, BorderLayout.SOUTH);

        add(centre, BorderLayout.CENTER);

        JPanel droite = new JPanel();
        droite.setLayout(new BoxLayout(droite, BoxLayout.Y_AXIS));
        droite.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        droite.add(new JLabel("Joueur rouge :"));
        droite.add(nomRouge);
        droite.add(Box.createVerticalStrut(8));

        droite.add(new JLabel("Joueur bleu :"));
        droite.add(nomBleu);
        droite.add(Box.createVerticalStrut(12));

        droite.add(btnDemarrer);
        droite.add(Box.createVerticalStrut(15));

        droite.add(new JLabel("Carte en attente :"));

        zoneAttente.setPreferredSize(new Dimension(180, 130));
        zoneAttente.setMaximumSize(new Dimension(180, 130));
        droite.add(zoneAttente);

        droite.add(Box.createVerticalStrut(15));
        droite.add(lblTour);
        droite.add(Box.createVerticalStrut(8));
        droite.add(lblMessage);

        droite.add(Box.createVerticalStrut(15));
        droite.add(btnAnnuler);
        droite.add(Box.createVerticalStrut(8));
        droite.add(btnPasser);

        add(droite, BorderLayout.EAST);

        btnDemarrer.addActionListener(e -> demarrer());
        btnAnnuler.addActionListener(e -> annuler());
        btnPasser.addActionListener(e -> passer());
    }

    private void construireBoutons() {

        zonePlateau.setLayout(new GridLayout(5, 5));

        for (int l = 4; l >= 0; l--) {
            for (int c = 0; c < 5; c++) {

                CelluleGraphique b = new CelluleGraphique(l, c);

                cases[l][c] = b;
                zonePlateau.add(b);

                b.afficher(null, false, false, false);

                b.addActionListener(e ->
                        cliquerCase(b.ligne, b.colonne));
            }
        }

        zoneRouge.setLayout(new GridLayout(1, 2));
        zoneBleue.setLayout(new GridLayout(1, 2));

        for (int camp = 0; camp < 2; camp++) {
            for (int i = 0; i < 2; i++) {

                final int numero = i;

                CarteGraphique b = new CarteGraphique();
                mains[camp][i] = b;

                if (camp == 0) {
                    zoneRouge.add(b);
                } else {
                    zoneBleue.add(b);
                }

                b.setEnabled(false);

                b.addActionListener(e -> choisirCarte(numero));
            }
        }

        zoneAttente.setLayout(new GridLayout(1, 1));
        zoneAttente.add(attente);

        attente.setEnabled(false);

        btnAnnuler.setEnabled(false);
        btnPasser.setEnabled(false);
    }

    // Démarrage de la partie
    private void demarrer() {

        String r = nomRouge.getText().trim();
        String b = nomBleu.getText().trim();

        if (r.isEmpty() || b.isEmpty()) {
            lblMessage.setText("Saisissez deux noms.");
            return;
        }

        // Dans Partie : joueur1 = Bleu, joueur2 = Rouge.
        // On passe donc le nom bleu en premier.
        partie = new Partie(b, r);

        btnDemarrer.setEnabled(false);
        nomRouge.setEditable(false);
        nomBleu.setEditable(false);

        lblMessage.setText("Choisissez une carte.");

        effacerChoix();
        actualiser();
    }

    private void effacerChoix() {

        index = -1;
        ligne = -1;
        colonne = -1;
    }

    // Sélection d'une carte
    private void choisirCarte(int i) {

        if (partie == null || partie.estTerminee()) {
            return;
        }

        index = i;
        ligne = -1;
        colonne = -1;

        lblMessage.setText(
                partie.joueurActifPeutBouger()
                ? "Choisissez une origine."
                : "Validez l'echange sans mouvement."
        );

        actualiser();
    }

    // Clic sur une case du plateau
    private void cliquerCase(int l, int c) {

        if (partie == null || partie.estTerminee()
                || index < 0) {
            return;
        }

        if (ligne < 0) {

            ligne = l;
            colonne = c;

            lblMessage.setText("Choisissez une destination.");

        } else {

            String nom = partie.getJoueurActif().getNom();

            boolean ok = partie.jouerCoup(
                    ligne,
                    colonne,
                    l,
                    c,
                    index
            );

            lblMessage.setText(
                    ok ? nom + " a joue."
                       : "Deplacement refuse."
            );

            effacerChoix();
        }

        actualiser();
    }

    // Annulation de la sélection
    private void annuler() {

        effacerChoix();

        lblMessage.setText("Choisissez une carte.");

        actualiser();
    }

    // Passage forcé et échange de carte
    private void passer() {

        if (partie == null || index < 0) {
            return;
        }

        boolean ok = partie.passerTour(index);

        lblMessage.setText(
                ok ? "Carte echangee, aucun pion deplace."
                   : "Passage refuse."
        );

        effacerChoix();
        actualiser();
    }

    // Vérifie si une pièce peut se déplacer avec une carte
    private boolean aDestination(int i, int l, int c) {

        Carte carte = partie.getJoueurActif().getMain()[i];

        boolean[][] destinations =
                partie.getCasesAccessibles(l, c, carte);

        for (boolean[] rangee : destinations) {
            for (boolean destination : rangee) {
                if (destination) {
                    return true;
                }
            }
        }

        return false;
    }

    // Vérifie si une carte permet au moins un déplacement
    private boolean carteJouable(int i) {

        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {

                if (aDestination(i, l, c)) {
                    return true;
                }
            }
        }

        return false;
    }

    // Actualisation de toute l'interface
    private void actualiser() {

        if (partie == null) {
            return;
        }

        Joueur joueur = partie.getJoueurActif();

        boolean fini = partie.estTerminee();
        boolean bloque = !fini
                && !partie.joueurActifPeutBouger();

        if (fini) {

            lblTour.setText(
                    partie.getVainqueur().getNom() + " gagne !"
            );

            lblMessage.setText("Partie terminee.");

        } else {

            lblTour.setText(
                    joueur.getNom()
                    + (bloque
                    ? " : echange obligatoire"
                    : " : a vous de jouer")
            );
        }

        // Affichage des cartes des deux joueurs
        for (int camp = 0; camp < 2; camp++) {

            String couleur = camp == 0 ? "rouge" : "bleu";

            // Dans Partie : joueur2 = Rouge et joueur1 = Bleu
            Joueur j = (camp == 0)
                    ? partie.getJoueur2()
                    : partie.getJoueur1();

            boolean auTrait = couleur.equalsIgnoreCase(
                    joueur.getCouleur()
            );

            for (int i = 0; i < 2; i++) {

                boolean actif = !fini && auTrait
                        && (bloque || carteJouable(i));

                mains[camp][i].afficher(
                        j.getMain()[i],
                        couleur,
                        auTrait && index == i,
                        actif
                );
            }
        }

        // Carte neutre
        attente.afficher(
                partie.getCarteNeutre(),
                joueur.getCouleur().toLowerCase(),
                false,
                false
        );

        // Masque des destinations
        boolean[][] cible = new boolean[5][5];

        if (index >= 0 && ligne >= 0) {

            Carte carte = joueur.getMain()[index];

            cible = partie.getCasesAccessibles(
                    ligne,
                    colonne,
                    carte
            );
        }

        // Affichage des cases
        for (CelluleGraphique[] rangee : cases) {

            for (CelluleGraphique b : rangee) {

                int l = b.ligne;
                int c = b.colonne;

                boolean origine = l == ligne && c == colonne;

                boolean jouable = false;

                if (!fini && !bloque && index >= 0) {

                    if (ligne < 0) {
                        jouable = aDestination(index, l, c);
                    } else {
                        jouable = cible[l][c];
                    }
                }

                b.afficher(
                        partie.getPlateau().getPion(l, c),
                        origine,
                        cible[l][c],
                        jouable
                );
            }
        }

        btnAnnuler.setEnabled(!fini && index >= 0);
        btnPasser.setEnabled(bloque && index >= 0);
    }
}
