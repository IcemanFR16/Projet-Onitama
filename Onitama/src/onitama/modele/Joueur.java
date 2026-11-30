package onitama.modele;
import onitama.modele.Carte; 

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
