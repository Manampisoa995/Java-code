
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Banque banque = new Banque();

    public static void main(String[] args) {

        int choix;

        do {

            afficherMenu();

            choix = lireInt("Votre choix : ");

            switch (choix) {

                case 1:
                    creerCompteCourant();
                    break;

                case 2:
                    creerCompteEpargne();
                    break;

                case 3:
                    banque.afficherTousLesComptes();
                    break;

                case 4:
                    rechercherCompte();
                    break;

                case 5:
                    deposerArgent();
                    break;

                case 6:
                    retirerArgent();
                    break;

                case 7:
                    effectuerTransfert();
                    break;

                case 8:
                    calculerInterets();
                    break;

                case 9:
                    afficherHistorique();
                    break;

                case 10:
                    banque.afficherComptesSuperieurs(100000);
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);

        scanner.close();
    }

    // Menu
    public static void afficherMenu() {

        System.out.println("\n========== GESTION BANCAIRE ==========");
        System.out.println("1. Creer un compte courant");
        System.out.println("2. Creer un compte epargne");
        System.out.println("3. Afficher tous les comptes");
        System.out.println("4. Rechercher un compte");
        System.out.println("5. Deposer de l'argent");
        System.out.println("6. Retirer de l'argent");
        System.out.println("7. Effectuer un transfert");
        System.out.println("8. Calculer les interets");
        System.out.println("9. Afficher l'historique");
        System.out.println("10. Comptes avec solde > 100000 Ar");
        System.out.println("0. Quitter");
        System.out.println("=====================================");
    }

    // Creer un compte courant
    public static void creerCompteCourant() {

        int numero = lireInt("Numero du compte : ");

        System.out.print("Nom du titulaire : ");
        String nom = scanner.nextLine();

        double solde = lireDouble("Solde initial : ");

        try {

            CompteCourant compte = new CompteCourant(
                numero, nom, solde
            );

            banque.ajouterCompte(compte);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    // Creer un compte epargne
    public static void creerCompteEpargne() {

        int numero = lireInt("Numero du compte : ");

        System.out.print("Nom du titulaire : ");
        String nom = scanner.nextLine();

        double solde = lireDouble("Solde initial : ");

        double taux = lireDouble("Taux d'interet (%) : ");

        try {

            CompteEpargne compte = new CompteEpargne(
                numero, nom, solde, taux
            );

            banque.ajouterCompte(compte);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    // Rechercher un compte
    public static void rechercherCompte() {

        int numero = lireInt("Numero du compte : ");

        Compte compte = banque.rechercherCompte(numero);

        if (compte == null) {

            System.out.println("Compte introuvable !");

        } else {

            compte.afficherInformations();
        }
    }

    // Depot
    public static void deposerArgent() {

        int numero = lireInt("Numero du compte : ");

        Compte compte = banque.rechercherCompte(numero);

        if (compte == null) {

            System.out.println("Compte introuvable !");
            return;
        }

        double montant = lireDouble("Montant du depot : ");

        compte.deposer(montant);

        System.out.println(
            "Solde actuel : " + compte.getSolde() + " Ar"
        );
    }

    // Retrait
    public static void retirerArgent() {

        int numero = lireInt("Numero du compte : ");

        Compte compte = banque.rechercherCompte(numero);

        if (compte == null) {

            System.out.println("Compte introuvable !");
            return;
        }

        double montant = lireDouble("Montant du retrait : ");

        compte.retirer(montant);

        System.out.println(
            "Solde actuel : " + compte.getSolde() + " Ar"
        );
    }

    // Transfert
    public static void effectuerTransfert() {

        int source = lireInt("Compte source : ");

        int destination = lireInt("Compte destination : ");

        double montant = lireDouble("Montant du transfert : ");

        banque.effectuerTransfert(
            source, destination, montant
        );
    }

    // Calcul des interets
    public static void calculerInterets() {

        int numero = lireInt("Numero du compte epargne : ");

        Compte compte = banque.rechercherCompte(numero);

        if (compte == null) {

            System.out.println("Compte introuvable !");
            return;
        }

        if (compte instanceof CompteEpargne) {

            CompteEpargne epargne = (CompteEpargne) compte;

            epargne.calculerInteret();

        } else {

            System.out.println(
                "Ce compte ne possede pas d'interets."
            );
        }
    }

    // Historique
    public static void afficherHistorique() {

        int numero = lireInt("Numero du compte : ");

        banque.afficherHistorique(numero);
    }

    // Lire un entier
    public static int lireInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                    scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Veuillez saisir un nombre entier."
                );
            }
        }
    }

    // Lire un nombre decimal
    public static double lireDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(
                    scanner.nextLine().replace(',', '.')
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Veuillez saisir un nombre valide."
                );
            }
        }
    }
}
