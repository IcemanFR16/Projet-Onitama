/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;
import onitama.modele.carte.Carte; 
/**
 *
 * @author Marmotte En Tongs
 */
public class Joueur {
    private String nom;
    private String couleur;
    private Carte[] main;
    
    public Joueur(String nom, String couleur, Carte[] main){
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
        Carte reference = main[index];
        main[index] = nouvellecarte;
        return reference;
    }
    
    
}
