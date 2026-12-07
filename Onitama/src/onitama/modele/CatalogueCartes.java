
package onitama.modele;

import java.util.ArrayList;

public class CatalogueCartes {

    public static ArrayList<Carte> creer() {
        ArrayList<Carte> cartes = new ArrayList<>();

        cartes.add(new Carte("Tigre", "bleu", convertirDeplacements(new int[][]{{2, 0}, {-1, 0}})));
        cartes.add(new Carte("Dragon", "rouge", convertirDeplacements(new int[][]{{1, -2}, {1, 2}, {-1, -1}, {-1, 1}})));
        cartes.add(new Carte("Grenouille", "rouge", convertirDeplacements(new int[][]{{0, -2}, {1, -1}, {-1, 1}})));
        cartes.add(new Carte("Lapin", "bleu", convertirDeplacements(new int[][]{{0, 2}, {1, 1}, {-1, -1}})));
        cartes.add(new Carte("Crabe", "bleu", convertirDeplacements(new int[][]{{0, -2}, {1, 0}, {0, 2}})));
        cartes.add(new Carte("Éléphant", "rouge", convertirDeplacements(new int[][]{{0, -1}, {1, -1}, {1, 1}, {0, 1}})));
        cartes.add(new Carte("Oie", "bleu", convertirDeplacements(new int[][]{{1, -1}, {0, -1}, {0, 1}, {-1, 1}})));
        cartes.add(new Carte("Coq", "rouge", convertirDeplacements(new int[][]{{1, 1}, {0, -1}, {0, 1}, {-1, -1}})));
        cartes.add(new Carte("Singe", "bleu", convertirDeplacements(new int[][]{{1, -1}, {1, 1}, {-1, -1}, {-1, 1}})));
        cartes.add(new Carte("Mante", "rouge", convertirDeplacements(new int[][]{{1, -1}, {1, 1}, {-1, 0}})));
        cartes.add(new Carte("Cheval", "rouge", convertirDeplacements(new int[][]{{1, 0}, {0, -1}, {-1, 0}})));
        cartes.add(new Carte("Bœuf", "bleu", convertirDeplacements(new int[][]{{1, 0}, {0, 1}, {-1, 0}})));
        cartes.add(new Carte("Grue", "bleu", convertirDeplacements(new int[][]{{1, 0}, {-1, -1}, {-1, 1}})));
        cartes.add(new Carte("Sanglier", "rouge", convertirDeplacements(new int[][]{{1, 0}, {0, -1}, {0, 1}})));
        cartes.add(new Carte("Anguille", "bleu", convertirDeplacements(new int[][]{{1, -1}, {0, 1}, {-1, -1}})));
        cartes.add(new Carte("Cobra", "rouge", convertirDeplacements(new int[][]{{1, 1}, {0, -1}, {-1, 1}})));

        return cartes;
    }

    public static boolean[][] convertirDeplacements(int[][] vecteurs) {
        boolean[][] tableau = new boolean[5][5];

        for (int[] vecteur : vecteurs) {
            int ligne = 2 - vecteur[0];
            int colonne = 2 + vecteur[1];

            tableau[ligne][colonne] = true;
        }

        return tableau;
    }
}
