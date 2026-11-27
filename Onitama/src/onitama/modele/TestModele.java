/*
On changera le nom plus tard
*/


package onitama.modele;

public class TestModele {

    public static void main(String[] args) {
        System.out.println("Tests du modele Onitama");
        Pion maitre = new Pion("rouge", "maitre");
        Pion disciple = new Pion("bleu", "disciple");
        System.out.println(maitre.getCouleur());   // attendu : rouge
        System.out.println(maitre.estMaitre());    // attendu : true
        System.out.println(disciple.estMaitre());  // attendu : false
    }
}