package onitama.modele;

/**
 * Représente un joueur d'Onitama avec son numéro (1 ou 2),
 * sa couleur et sa main de deux cartes.
 */

public class Joueur {

    private final String nom;
    private final int numero; // 1 (bas du plateau) ou 2 (haut du plateau)
    private final String couleur;
    private final Carte[] main;

    public Joueur(String nom, int numero, String couleur) {
        this.nom = nom;
        this.numero = numero;
        this.couleur = couleur;
        this.main = new Carte[2];
    }

    public String getNom() {
        return nom;
    }

    public int getNumero() {
        return numero;
    }

    public String getCouleur() {
        return couleur;
    }

    public Carte[] getMain() {
        return main;
    }

    /**
     * Remplace l'une des deux cartes de la main du joueur.
     *
     * @param indexCarte    0 pour la carte de gauche, 1 pour celle de droite
     * @param nouvelleCarte la carte récupérée depuis le centre
     */
    public void setCarteMain(int indexCarte, Carte nouvelleCarte) {
        if (indexCarte == 0 || indexCarte == 1) {
            this.main[indexCarte] = nouvelleCarte;
        }
    }
}