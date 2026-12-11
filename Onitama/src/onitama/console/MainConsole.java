package onitama.console;

import java.util.Scanner;
import onitama.modele.Carte;
import onitama.modele.Joueur;
import onitama.modele.Partie;
import onitama.modele.Pion;
import onitama.modele.Plateau;

/**
 * Interface en ligne de commande permettant de jouer une partie complète d'Onitama.
 */
public class MainConsole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Partie partie = new Partie("Joueur 1", "Joueur 2");

        System.out.println("=== BIENVENUE DANS ONITAMA ===");

        while (!partie.estTerminee()) {
            Joueur actif = partie.getJoueurActif();
            System.out.println("\n----------------------------------------");
            System.out.println("Tour de : " + actif.getNom() + " (" + actif.getCouleur() + ")");
            System.out.println("Carte neutre : " + partie.getCarteNeutre());
            partie.getPlateau().afficherConsole();

            Carte[] main = actif.getMain();
            System.out.println("Vos cartes :");
            System.out.println("  [0] " + main[0]);
            afficherGrilleCarte(main[0]);
            System.out.println("  [1] " + main[1]);
            afficherGrilleCarte(main[1]);

            // Cas particulier : aucun déplacement possible -> échange obligatoire d'une carte
            if (!partie.joueurActifPeutBouger()) {
                System.out.println("Aucun déplacement possible ! Choisissez une carte à échanger (0 ou 1) :");
                int indexCarte = scanner.nextInt();
                if (!partie.passerTour(indexCarte)) {
                    System.out.println("Choix invalide, réessayez.");
                }
                continue;
            }

            System.out.print("Choisissez une carte (0 ou 1) : ");
            int indexCarte = scanner.nextInt();

            System.out.print("Ligne et colonne du pion à déplacer (ex: 4 2) : ");
            int ligneDepart = scanner.nextInt();
            int colDepart = scanner.nextInt();

            System.out.print("Ligne et colonne de destination (ex: 3 2) : ");
            int ligneArrivee = scanner.nextInt();
            int colArrivee = scanner.nextInt();

            if (!partie.jouerCoup(ligneDepart, colDepart, ligneArrivee, colArrivee, indexCarte)) {
                System.out.println("Coup invalide ! Vérifiez le pion, la carte et la case d'arrivée.");
            }
        }

        System.out.println("\n========================================");
        partie.getPlateau().afficherConsole();
        System.out.println("VICTOIRE DE " + partie.getVainqueur().getNom().toUpperCase() + " !");
        scanner.close();
    }

    /**
     * Affiche la grille 5x5 d'une carte dans la console (P = pion, X = déplacement).
     */
    public static void afficherGrilleCarte(Carte carte) {
        for (int i = 0; i < 5; i++) {
            System.out.print("    ");
            for (int j = 0; j < 5; j++) {
                if (i == 2 && j == 2) {
                    System.out.print("P ");
                } else if (carte.estDeplacementValide(i, j)) {
                    System.out.print("X ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}