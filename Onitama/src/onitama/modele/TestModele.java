package onitama.modele;

/**
 * Classe de tests unitaires manuels permettant de vérifier le bon fonctionnement
 * des classes du modèle (Pion, Plateau, CatalogueCartes et Partie).
 */
public class TestModele {

    public static void main(String[] args) {
        System.out.println("=== TESTS DU MODÈLE ONITAMA ===\n");

        // 1. Tests de la classe Pion et Joueur
        Joueur j1 = new Joueur("Joueur 1", 1, "Bleu");
        Joueur j2 = new Joueur("Joueur 2", 2, "Rouge");
        Pion maitre = new Pion(j2, true);
        Pion etudiant = new Pion(j1, false);

        System.out.println("Couleur du maître : " + maitre.getProprietaire().getCouleur()); // attendu : Rouge
        System.out.println("Est un maître : " + maitre.estMaitre());                        // attendu : true
        System.out.println("Est un étudiant : " + !etudiant.estMaitre());                   // attendu : true

        // 2. Tests de la classe Plateau
        Plateau plateau = new Plateau();
        System.out.println("\n--- Plateau vide ---");
        plateau.afficherConsole();

        plateau.initialiserPions(j1, j2);
        System.out.println("--- Plateau initialisé ---");
        plateau.afficherConsole();

        System.out.println("Maître J2 bien placé en (0, 2) : " + plateau.getPion(0, 2).estMaitre()); // attendu : true
        plateau.setPion(0, 2, null);
        System.out.println("Case (0, 2) vidée : " + (plateau.getPion(0, 2) == null));              // attendu : true

        // 3. Tests du CatalogueCartes
        Carte[] cartes = CatalogueCartes.creerToutesLesCartes();
        System.out.println("\nNombre total de cartes : " + cartes.length);                           // attendu : 16
        System.out.println("Carte 0 : " + cartes[0]);                                               // attendu : Tigre (Bleu)
        System.out.println("Carte 1 : " + cartes[1]);                                               // attendu : Dragon (Rouge)

        // 4. Test rapide d'une Partie (distribution et déplacements)
        Partie partie = new Partie("Alice", "Bob");
        System.out.println("\nJoueur qui commence : " + partie.getJoueurActif().getNom()
                + " (Carte neutre : " + partie.getCarteNeutre() + ")");
    }
}