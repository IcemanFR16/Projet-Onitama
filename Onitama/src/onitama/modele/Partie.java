/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;
import onitama.modele.Joueur;
import onitama.modele.Carte;
import onitama.modele.Plateau;
/**
 *
 * @author Marmotte En Tongs
 */
public class Partie {
    private Plateau plateau;
    private Joueur rouge;
    private Joueur bleu;
    private Joueur courant;
    private Joueur gagnant;
    private Carte attente;
    private String motifVictoire;
    
    public void Partie(String nomR, String nomB, Carte[] tirage){
        /*Attribue les cartes et cree la classe joueur*/
        rouge = new Joueur(nomR,"rouge",new Carte[]{tirage[0],tirage[1]});
        bleu = new Joueur(nomB,"rouge",new Carte[]{tirage[2],tirage[3]});
        attente = tirage[4];
        
        /*Détermine le premier joueur*/
        if(tirage[4].getSceau().equals("soleil")){
            courant=rouge;
        }
        else{
            courant=bleu;
        }
        gagnant=null;
        motifVictoire="";
        /*Creation du plateau*/
        plateau = new Plateau();
        plateau.initialiser();
    }
    public Plateau getPlateau() {
    return this.plateau;
    }

    public Joueur getJoueur(String couleur) {
        if (couleur.equals("rouge")) {
            return this.rouge;
        } else if (couleur.equals("bleu")) {
            return this.bleu;
        }
        System.out.println("Invalide couleur");
        return null;
       
    }

    public Joueur getCourant() {
        return this.courant;
    }

    public Carte getAttente() {
        return this.attente;
    }

    public Joueur getGagnant() {
        return this.gagnant;
    }

    public String getMotifVictoire() {
        return this.motifVictoire;
    }
    public boolean estTerminee() {
        /*retourne le boolean*/
        return gagnant!=null;
    }
    public boolean[][] destinations(int i,int l,int c){
    boolean[][] reponse = new boolean[5][5];
    /*Initialise le tableau a false*/
    for(int x=0;x<5;x++){
        for(int y=0;y<5;y++){
            reponse[x][y]=false;
        }
        
    }
    /*Conditions de validités*/
    if(i>=0 && i>=1 && l>=0 && c>=0 && !this.estTerminee() ){
        /*A verifier, j'ai voulu decaler de l et de c la position des deplacements de la carte.
        La condition sert a ne pas depasser la longueur du plateau*/
        for(int x=0;x<5;x++){
            for(int y=0;y<5;y++)
                if(x+l<5 && y+c<5){
                    if(courant.getCarte(i).autorise(courant.getCouleur(),x,y)){
                        /*ATTENTION ! LE -2 ajouté ici rappelle queee le joueur est au centre de la carte*/
                        if(this.getPlateau().getPion(x+l-2, y+c-2) !=null){
                            if(!this.getPlateau().getPion(x+l-2, y+c-2).getCouleur().equals(courant.getCouleur())){
                                reponse[x+l-2][y+c-2]=true;
                            }
                        }
                        
                    }
                }
            }
    }
    return reponse;
    }
    public boolean aUncoup(){
        boolean reponse = false;
        for(int x=0;x<5;x++){
            for(int y=0;y<5;y++){
                Pion currentPion =this.getPlateau().getPion(x, y);
                if(currentPion!=null){
                    if(currentPion.getCouleur().equals(courant.getCouleur())){
                        /*Tester pour les deux cartes*/
                        for(int a=0;a<2;a++){
                        boolean[][] dest = this.destinations(a, x, y);
                        for(int xc=0;xc<5;xc++){
                            for(int yc=0;yc<5;yc++){
                                if(dest[xc][yc]){
                                    reponse=true;
                                }
                            }
                        }
                        }
                    }
                }
            }
        }
    return reponse;
    }
    
    public boolean Jouer(int i, int l,int c, int ld, int cd){
        if(l<5 && l>=0 && c<5 && c>=0 && ld<5 && ld>=0 && cd<5 && cd>=0){
            if(this.destinations(i,l,c)[ld][cd]){
                if(this.getPlateau().getPion(ld,cd).estMaitre()){
                    this.gagnant=courant;
                    this.motifVictoire = "Le maitre a été capturé";
                }
                /*deplace le pion*/
                this.getPlateau().placer(ld, cd, this.getPlateau().getPion(l,c));
                this.getPlateau().placer(l,c,null);
                this.finirTour(i);
                return true;
            }
        
        }
        return false;
        
    }
    public void finirTour(int i){
                /*echange de carte*/
                this.attente = this.getCourant().remplacerCarte(i, this.attente);
                
                /*Echange du joueur courant*/
                if(this.courant==this.rouge){
                    this.courant = this.bleu;
                }
                else{this.courant = this.rouge;}
    }
}
