package onitama.modele;

/**
 * Représente une carte de déplacement d'Onitama.
 * Les déplacements autorisés sont stockés dans une grille boolean[5][5]
 * où la case [2][2] correspond à la position actuelle du pion.
 */
public class Carte {

    private final String nom;
    private final String couleur; // Détermine qui commence si la carte est au centre
    private final boolean[][] grilleDeplacements;

    public Carte(String nom, String couleur, boolean[][] grilleDeplacements) {
        this.nom = nom;
        this.couleur = couleur;
        this.grilleDeplacements = grilleDeplacements;
    }

    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }

    public boolean[][] getGrilleDeplacements() {
        return grilleDeplacements;
    }

    /**
     * Indique si la case (ligne, colonne) de la grille 5x5 est un déplacement valide.
     */
    public boolean estDeplacementValide(int ligne, int colonne) {
        return grilleDeplacements[ligne][colonne];
    }

    @Override
    public String toString() {
        return nom + " (" + couleur + ")";
    }
}