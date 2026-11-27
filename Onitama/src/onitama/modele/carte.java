/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author Utilisateur
 */
public class carte {
    
public class Carte {

    private String nom;
    private String sceau;
    private int[][] motifs;

    public Carte(String nom, String sceau, int[][] motifs) {
        this.nom = nom;
        this.sceau = sceau;

        // Copie privée de chaque couple
        this.motifs = motifs;
    }

    public String getNom() {
        return nom;
    }

    public String getSceau() {
        return sceau;
    }

    public boolean autorise(String couleur, int dl, int dc) {

        // Bleu inverse les deux signes
        if (couleur.equals("Bleu")) {
            dl = -dl;
            dc = -dc;
        }

        for (int i = 0; i < motifs.length; i++) {
            if (motifs[i][0] == dl && motifs[i][1] == dc) {
                return true;
            }
        }

        return false;
    }
}

     

    
}
