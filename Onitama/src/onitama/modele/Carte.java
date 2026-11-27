/*
Carte
*/

package onitama.modele;

public class Carte {

    private final String nom;
    private final String sceau;
    private final int[][] motifs; // couples (ligne, colonne) vus par Rouge

    public Carte(String nom, String sceau, int[][] motifs) {
        this.nom = nom;
        this.sceau = sceau;
        // on copie chaque couple pour que personne ne puisse le modifier
        this.motifs = new int[motifs.length][2];
        for (int i = 0; i < motifs.length; i++) {
            this.motifs[i][0] = motifs[i][0];
            this.motifs[i][1] = motifs[i][1];
        }
    }

    public String getNom() {
        return nom;
    }

    public String getSceau() {
        return sceau;
    }

    public boolean autorise(String couleur, int dl, int dc) {
        // Bleu joue en face : on tourne le déplacement d'un demi-tour
        if ("bleu".equals(couleur)) {
            dl = -dl;
            dc = -dc;
        }
        for (int[] motif : motifs) {
            if (motif[0] == dl && motif[1] == dc) {
                return true;
            }
        }
        return false;
    }
}