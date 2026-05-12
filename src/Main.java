import java.util.Random;
import java.util.Scanner;

public class Main {

    // Constantes du jeu (final = valeur fixe, impossible à modifier)
    public static final int NOMBRE_MIN = 1;
    public static final int NOMBRE_MAX = 100;
    public static final int ESSAIS_MAX = 10;

    public static void main(String[] args) {

        // ÉTAPE 1 : Générer un nombre aléatoire entre 1 et 100

        // Random est plus propre que Math.random() pour les entiers
        Random random = new Random();

        // nextInt(100) génère un nombre entre 0 et 99 → on ajoute 1 pour avoir 1-100
        int nombreSecret = random.nextInt(NOMBRE_MAX) + NOMBRE_MIN;

        // ÉTAPE 2 : Préparer le Scanner pour lire l'entrée clavier

        Scanner scanner = new Scanner(System.in);

        // Variables de jeu
        int essaisRestants = ESSAIS_MAX;  // Compteur d'essais restants
        boolean aGagne = false;           // Indique si le joueur a gagné


        // ÉTAPE 3 : Afficher les règles du jeu

        System.out.println("------------------------------------------------------//");
        System.out.println("      JEU DE DEVINETTES — JAVA             ");
        System.out.println("-----------------------------------------------------//");
        System.out.println(" J'ai choisi un nombre entre " + NOMBRE_MIN + " et " + NOMBRE_MAX + ".  ║");
        System.out.println("Tu as " + ESSAIS_MAX + " essais pour le trouver.    //");
        System.out.println("-------------------------------------------------------\n");

        // ÉTAPE 4 : Boucle principale du jeu
        // si ya le temps d'essai qui reste encor la boucle continue
        while (essaisRestants > 0 && !aGagne) {

            System.out.println(" Essai " + (ESSAIS_MAX - essaisRestants + 1) + "/" + ESSAIS_MAX
                    + " — Il te reste " + essaisRestants + " essai(s).");
            System.out.print("   Entre un nombre : ");

            // ÉTAPE 5 : Lire l'entrée utilisateur avec gestion d'erreur

            int proposition = 0;
            boolean entreeValide = false;

            // On vérifie que l'utilisateur entre bien un entier
            while (!entreeValide) {
                try {
                    proposition = scanner.nextInt();  // Lecture de l'entier
                    entreeValide = true;              // Si on arrive ici, pas d'exception

                    // Vérification que le nombre est dans la plage attendue
                    if (proposition < NOMBRE_MIN || proposition > NOMBRE_MAX) {
                        System.out.print("Entre un nombre entre " + NOMBRE_MIN
                                + " et " + NOMBRE_MAX + " : ");
                        entreeValide = false;
                    }

                } catch (java.util.InputMismatchException e) {
                    // L'utilisateur a entré du texte au lieu d'un nombre
                    System.out.print("Ce n'est pas un nombre valide. Réessaie : ");
                    scanner.next(); // Vider le buffer du scanner
                }
            }

            // -----------------------------------------------
            // ÉTAPE 6 : Comparer la proposition au nombre secret
            // -----------------------------------------------
            if (proposition == nombreSecret) {
                // Bonne réponse : le joueur a gagné !
                aGagne = true;

            } else if (proposition < nombreSecret) {
                // Proposition trop petite
                System.out.println(" Trop petit ! Le nombre secret est plus grand.\n");

            } else {
                // Proposition trop grande
                System.out.println("  Trop grand ! Le nombre secret est plus petit.\n");
            }

            // Décrémenter le compteur d'essais
            essaisRestants--;
        }

        // -----------------------------------------------
        // ÉTAPE 7 : Afficher le résultat final
        // -----------------------------------------------
        System.out.println(" --------------------------");

        if (aGagne) {
            int essaisUtilises = ESSAIS_MAX - essaisRestants;
            System.out.println(" FÉLICITATIONS ! Tu as trouvé le nombre " + nombreSecret
                    + " en " + essaisUtilises + " essai(s) !");
        } else {
            // Le joueur a utilisé tous ses essais sans trouver
            System.out.println(" PERDU ! Le nombre secret était : " + nombreSecret);
            System.out.println(" --------------------------");

            System.out.println("   Bonne chance pour la prochaine fois !");
        }



        // Fermeture du scanner (bonne pratique)
        scanner.close();
    }
}