
package onitama.ihm;

import javax.swing.*;
import java.awt.*;
import onitama.modele.Pion;

public class CelluleGraphique extends JButton {

    final int ligne;
    final int colonne;

    private static final ImageIcon[][] ICONES = {

        {
            icone("rouge_disciple"),
            icone("rouge_maitre")
        },

        {
            icone("bleu_disciple"),
            icone("bleu_maitre")
        }

    };

    private static ImageIcon icone(String nom) {

        java.net.URL url =
            CelluleGraphique.class.getResource(
                "/images/" + nom + ".jpg"
            );

        if (url == null) {
            throw new IllegalStateException(
                "Image introuvable : " + nom
            );
        }

        return new ImageIcon(url);
    }

    public CelluleGraphique(int l, int c) {

        ligne = l;
        colonne = c;

        setPreferredSize(new Dimension(76, 76));

        setMargin(new Insets(0, 0, 0, 0));

        setOpaque(true);
    }

    public void afficher(
        Pion p,
        boolean origine,
        boolean cible,
        boolean actif
    ) {

        ImageIcon image = null;

        if (p != null) {

            int camp =
                "rouge".equals(p.getProprietaire().getCouleur()) ? 0 : 1;

            image = ICONES[camp][p.estMaitre() ? 1 : 0];
        }

        setIcon(image);
        setDisabledIcon(image);

        boolean temple =
            colonne == 2 && (ligne == 0 || ligne == 4);

        setBackground(
            temple
                ? new Color(236, 207, 153)
                : Color.WHITE
        );

        Color bord;

        if (origine) {
            bord = Color.BLUE;
        }
        else if (cible) {
            bord = new Color(0, 115, 75);
        }
        else {
            bord = Color.GRAY;
        }

        setBorder(
            BorderFactory.createLineBorder(
                bord,
                origine || cible ? 4 : 1
            )
        );

        setEnabled(actif);

        setToolTipText(
            "" + (char) ('A' + colonne) + (ligne + 1)
        );
    }
}

