/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author Marmotte En Tongs
 */
public class Joueur {
    private String nom;
    private String couleur;
    private Carte[] main;
    
    public Joueur(String nom, String couleur, String main){
        this.nom = nom;
        this.couleur = couleur;
        this.main = main;
        
    }
    public String getNom(){
        return nom;
    }
    public String getCouleur(){
        return couleur;
    }
    public Carte getCarte(int index){
        return main[index];
    }
    public Carte remplacerCarte(int index, Carte nouvellecarte){
        Carte reference = main[i];
        main[i] = nouvellecarte;
        return reference;
    }
    
    
}
