/*

*/

package onitama.modele;

public class Plateau {

    public static final int TAILLE = 5;
    private final Pion[][] cases; // null = case vide

    public Plateau() {
        cases = new Pion[TAILLE][TAILLE];
    }

    void initialiser() {
        // vider le plateau
        for (int l = 0; l < TAILLE; l++) {
            for (int c = 0; c < TAILLE; c++) {
                cases[l][c] = null;
            }
        }
        // placer les 10 pions, le maître au milieu
        for (int c = 0; c < TAILLE; c++) {
            String role = (c == 2) ? "maitre" : "disciple";
            cases[0][c] = new Pion("rouge", role);
            cases[4][c] = new Pion("bleu", role);
        }
    }

    public boolean estDansPlateau(int l, int c) {
        return l >= 0 && l < TAILLE && c >= 0 && c < TAILLE;
    }

    public Pion getPion(int l, int c) {
        return cases[l][c];
    }

    void placer(int l, int c, Pion pion) {
        cases[l][c] = pion;
    }

    Pion deplacer(int l, int c, int ld, int cd) {
        Pion capture = cases[ld][cd]; // mémoriser avant d'écraser
        cases[ld][cd] = cases[l][c];
        cases[l][c] = null;
        return capture;
    }
 
    public boolean estTempleAdverse(String couleur, int l, int c) {
        int ligneTemple = "rouge".equals(couleur) ? 4 : 0; // condition ? a : b signifie si la condition vraie, a, sinon b
        return l == ligneTemple && c == 2;
    }
}