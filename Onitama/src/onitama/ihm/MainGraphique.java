
package onitama.ihm;

import javax.swing.SwingUtilities;
public class MainGraphique {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            FenetreJeu fenetre = new FenetreJeu();
            fenetre.setVisible(true);
        });

    }
}
