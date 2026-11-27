/*
On changera le nom plus tard
*/


package onitama.modele;
import onitama.console.MainConsole;

public class TestModele {

    public static void main(String[] args) {
        // System.out.println("Tests du modele Onitama");
        // Partie du pion
        Pion maitre = new Pion("rouge", "maitre");
        Pion disciple = new Pion("bleu", "disciple");
        System.out.println(maitre.getCouleur());   // attendu : rouge
        System.out.println(maitre.estMaitre());    // attendu : true
        System.out.println(disciple.estMaitre());  // attendu : false
        
        // Partie du plateau
        Plateau p = new Plateau();
        p.initialiser();
        System.out.println(p.getPion(0, 2).estMaitre());          // true
        System.out.println(p.estTempleAdverse("bleu", 0, 2));     // true
        p.placer(0, 2, null);
        System.out.println(p.estTempleAdverse("bleu", 0, 2));     // true
        
        // Partie de la console
        Plateau vide = new Plateau();
        MainConsole.afficherPlateau(vide);
        vide.initialiser();
        MainConsole.afficherPlateau(vide);
        
        // Partie des cartes
        Carte dragon = new Carte("Dragon", "rouge",
                new int[][]{{1, -2}, {1, 2}, {-1, -1}, {-1, 1}});
        System.out.println(dragon.autorise("rouge", 1, 2));    // true
        System.out.println(dragon.autorise("rouge", -1, -2));  // false
        System.out.println(dragon.autorise("bleu", 1, 2));     // false
        System.out.println(dragon.autorise("bleu", -1, -2));   // true
        
        // Partie du catalogue
        java.util.ArrayList<Carte> cartes = CatalogueCartes.creer();
        System.out.println(cartes.size());   // 16
        System.out.println(cartes.get(0).getNom() + " / " + cartes.get(0).getSceau()); // Tigre / bleu
        System.out.println(cartes.get(1).getNom() + " / " + cartes.get(1).getSceau()); // Dragon / rouge
    }
}