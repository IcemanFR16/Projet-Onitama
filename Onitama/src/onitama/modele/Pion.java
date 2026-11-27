/*
En gros cette classe sert à définir les pions
*/

package onitama.modele;

public class Pion {

    private final String couleur; // "rouge" ou "bleu"
    private final String role;    // "maitre" ou "disciple"

    public Pion(String couleur, String role) {
        this.couleur = couleur;
        this.role = role;
    }

    public String getCouleur() {
        return couleur;
    }

    public boolean estMaitre() {
        return "maitre".equals(role);
    }
}

