
package onitama.ihm;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.Map;
import java.util.HashMap;

import onitama.modele.Carte;

public class CarteGraphique extends JButton {

    private static final Map<String, ImageIcon> cache =
        new HashMap<>();

    private static String fichier(String nom) {

        switch (nom) {

            case "Tigre": return "tiger.jpg";
            case "Dragon": return "dragon.jpg";
            case "Grenouille": return "frog.jpg";
            case "Lapin": return "rabbit.jpg";
            case "Crabe": return "crab.jpg";
            case "Éléphant": return "elephant.jpg";
            case "Oie": return "goose.jpg";
            case "Coq": return "rooster.jpg";
            case "Singe": return "monkey.jpg";
            case "Mante": return "mantis.jpg";
            case "Cheval": return "horse.jpg";
            case "Bœuf": return "ox.jpg";
            case "Grue": return "crane.jpg";
            case "Sanglier": return "boar.jpg";
            case "Anguille": return "eel.jpg";
            case "Cobra": return "cobra.jpg";

            default:
                throw new IllegalArgumentException(nom);
        }
    }

    private static ImageIcon charger(
        Carte carte,
        String sens
    ) {

        String nom = fichier(carte.getNom());

        String cle = sens + "/" + nom;

        ImageIcon icone = cache.get(cle);

        if (icone != null) {
            return icone;
        }

        URL url = CarteGraphique.class.getResource(
            "/images/cartes/" + nom
        );

        if (url == null) {
            throw new IllegalStateException(
                "Carte absente : " + nom
            );
        }

        ImageIcon source = new ImageIcon(url);

        int w = 190;

        int h = (int) Math.round(
            w * source.getIconHeight()
            / (double) source.getIconWidth()
        );

        BufferedImage image = new BufferedImage(
            w,
            h,
            BufferedImage.TYPE_INT_RGB
        );

        Graphics2D g = image.createGraphics();

        g.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BILINEAR
        );

        if ("bleu".equals(sens)) {

            g.translate(w, h);

            g.scale(-1, -1);
        }

        g.drawImage(
            source.getImage(),
            0,
            0,
            w,
            h,
            null
        );

        g.dispose();

        icone = new ImageIcon(image);

        cache.put(cle, icone);

        return icone;
    }

    public void afficher(
        Carte carte,
        String sens,
        boolean selection,
        boolean actif
    ) {

        ImageIcon photo = charger(carte, sens);

        setIcon(photo);

        setDisabledIcon(photo);

        setText(
            carte.getNom()
            + " (sceau "
            + carte.getCouleur()
            + ")"
        );

        setHorizontalTextPosition(CENTER);

        setVerticalTextPosition(BOTTOM);

        setMargin(new Insets(0, 0, 0, 0));

        setBorder(
            BorderFactory.createLineBorder(
                selection
                    ? new Color(0, 115, 75)
                    : Color.GRAY,
                selection ? 4 : 1
            )
        );

        setEnabled(actif);
    }
}
