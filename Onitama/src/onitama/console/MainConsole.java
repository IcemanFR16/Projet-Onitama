/*

*/

package onitama.console;

import onitama.modele.Pion;
import onitama.modele.Plateau;

public class MainConsole {

    public static void afficherPlateau(Plateau p) {
        // de la ligne du haut (4) vers celle du bas (0)
        for (int l = Plateau.TAILLE - 1; l >= 0; l--) {
            System.out.print(l + 1);
            for (int c = 0; c < Plateau.TAILLE; c++) {
                System.out.print(" " + symbole(p.getPion(l, c)));
            }
            System.out.println();
        }
        System.out.println("  A B C D E");
    }

    // caractère à afficher pour une case
    private static String symbole(Pion pion) {
        if (pion == null) {
            return ".";
        }
        String lettre = "rouge".equals(pion.getCouleur()) ? "r" : "b";
        return pion.estMaitre() ? lettre.toUpperCase() : lettre;
    }
}