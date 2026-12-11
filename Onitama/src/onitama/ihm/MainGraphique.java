
package onitama.ihm;

import javax.swing.SwingUtilities;
public class MainGraphique {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Fenetrejeu fenetre = new Fenetrejeu();
            fenetre.setVisible(true);
        });

    }
}
