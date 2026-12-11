package onitama.modele;

/**
 * Représente un pion sur le plateau d'Onitama (Maître ou Étudiant)
 * appartenant à l'un des deux joueurs.
 */

public class Pion {

    private final Joueur proprietaire;
    private final boolean estMaitre;

    public Pion(Joueur proprietaire, boolean estMaitre) {
        this.proprietaire = proprietaire;
        this.estMaitre = estMaitre;
    }

    public Joueur getProprietaire() {
        return proprietaire;
    }

    public boolean estMaitre() {
        return estMaitre;
    }

    @Override
    public String toString() {
        String role = estMaitre ? "M" : "E";
        return role + proprietaire.getNumero();
    }
}