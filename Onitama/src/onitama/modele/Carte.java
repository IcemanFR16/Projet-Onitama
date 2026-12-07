 package onitama.modele;

public class Carte {

    private final String nom;
    private final String sceau;
    private final boolean[][] motifs;   // grille 5x5 : true = case atteignable

    public Carte(String nom, String sceau, boolean[][] motifs) {
        this.nom = nom;
        this.sceau = sceau;

        // Copie : nouvelle grille, on recopie chaque case
        this.motifs = new boolean[5][5];
        for (int dl = 0; dl < 5; dl++) {
            for (int dc = 0; dc < 5; dc++) {
                this.motifs[dl][dc] = motifs[dl][dc];
            }
        }
    }

    public String getNom() {
        return nom;
    }

    public String getSceau() {
        return sceau;
    }

    // La grille est  écrite du point de vue du joueur rouge.
    // Pour le bleu, on retourne la grille (miroir) : 4 - indice.
    public boolean autorise(String couleur, int dl, int dc) {
        int ligne = dl;
        int colonne = dc;

        if (couleur.equalsIgnoreCase("bleu")) {
            ligne = 4 - dl;
            colonne = 4 - dc;
        } else if (!couleur.equalsIgnoreCase("rouge")) {
            // Couleur inconnue : on signale l'erreur au lieu de l'ignorer
            throw new IllegalArgumentException("Couleur inconnue : " + couleur);
        }

        // Sécurité : on reste dans la grille, sinon erreur d'indice
        if (ligne < 0 || ligne > 4 || colonne < 0 || colonne > 4) {
            return false;
        }

        // On lit directement la case : true si le mouvement est permis
        return motifs[ligne][colonne];
    }
}