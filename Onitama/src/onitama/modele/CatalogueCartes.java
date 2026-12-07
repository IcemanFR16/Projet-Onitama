package onitama.modele;

import java.util.ArrayList;

// Reconstitué à partir de l'annexe du sujet (pages 28-29).
// Déplacements donnés pour Rouge : {variation de ligne, variation de colonne}.
public class CatalogueCartes {

    public ArrayList<Carte> creer() {
        ArrayList<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Tigre", "bleu", this.convertirDeplacements(new int[][]{{2, 0}, {-1, 0}})));
        cartes.add(new Carte("Dragon", "rouge", this.convertirDeplacements(new int[][]{{1, -2}, {1, 2}, {-1, -1}, {-1, 1}})));
        cartes.add(new Carte("Grenouille", "rouge", this.convertirDeplacements(new int[][]{{0, -2}, {1, -1}, {-1, 1}})));
        cartes.add(new Carte("Lapin", "bleu", this.convertirDeplacements(new int[][]{{0, 2}, {1, 1}, {-1, -1}})));
        cartes.add(new Carte("Crabe", "bleu", this.convertirDeplacements(new int[][]{{0, -2}, {1, 0}, {0, 2}})));
        cartes.add(new Carte("Éléphant", "rouge", this.convertirDeplacements(new int[][]{{0, -1}, {1, -1}, {1, 1}, {0, 1}})));
        cartes.add(new Carte("Oie", "bleu", this.convertirDeplacements(new int[][]{{1, -1}, {0, -1}, {0, 1}, {-1, 1}})));
        cartes.add(new Carte("Coq", "rouge", this.convertirDeplacements(new int[][]{{1, 1}, {0, -1}, {0, 1}, {-1, -1}})));
        cartes.add(new Carte("Singe", "bleu", this.convertirDeplacements(new int[][]{{1, -1}, {1, 1}, {-1, -1}, {-1, 1}})));
        cartes.add(new Carte("Mante", "rouge", this.convertirDeplacements(new int[][]{{1, -1}, {1, 1}, {-1, 0}})));
        cartes.add(new Carte("Cheval", "rouge", this.convertirDeplacements(new int[][]{{1, 0}, {0, -1}, {-1, 0}})));
        cartes.add(new Carte("Bœuf", "bleu", this.convertirDeplacements(new int[][]{{1, 0}, {0, 1}, {-1, 0}})));
        cartes.add(new Carte("Grue", "bleu", this.convertirDeplacements(new int[][]{{1, 0}, {-1, -1}, {-1, 1}})));
        cartes.add(new Carte("Sanglier", "rouge", this.convertirDeplacements(new int[][]{{1, 0}, {0, -1}, {0, 1}})));
        cartes.add(new Carte("Anguille", "bleu", this.convertirDeplacements(new int[][]{{1, -1}, {0, 1}, {-1, -1}})));
        cartes.add(new Carte("Cobra", "rouge", this.convertirDeplacements(new int[][]{{1, 1}, {0, -1}, {-1, 1}})));
        
        return cartes;
    }
    public boolean[][] convertirDeplacements(int[][] vecteurs) {
    boolean[][] tableau = new boolean[5][5];

    for (int[] vecteur : vecteurs) {
        int ligne = 2 - vecteur[0];
        int colonne = 2 + vecteur[1];

        tableau[ligne][colonne] = true;
    }

    return tableau;
}
}
