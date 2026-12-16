
import java.util.ArrayList;

public class Banque {

    private ArrayList<Compte> comptes;

    public Banque() {
        comptes = new ArrayList<>();
    }

    // Ajouter un compte
    public void ajouterCompte(Compte compte) {

        if (rechercherCompte(compte.getNumero()) != null) {
            System.out.println(
                "Ce numero de compte existe deja !"
            );
            return;
        }

        comptes.add(compte);

        System.out.println("Compte cree avec succes !");
    }

    // Rechercher un compte
    public Compte rechercherCompte(int numero) {

        for (Compte compte : comptes) {

            if (compte.getNumero() == numero) {
                return compte;
            }
        }

        return null;
    }

    // Afficher tous les comptes
    public void afficherTousLesComptes() {

        if (comptes.isEmpty()) {
            System.out.println("Aucun compte disponible.");
            return;
        }

        for (Compte compte : comptes) {

            // Polymorphisme
            compte.afficherInformations();
        }
    }

    // Effectuer un transfert
    public boolean effectuerTransfert(
        int numeroSource,
        int numeroDestination,
        double montant
    ) {

        Compte source = rechercherCompte(numeroSource);

        Compte destination = rechercherCompte(
            numeroDestination
        );

        if (source == null || destination == null) {
            System.out.println("Compte introuvable !");
            return false;
        }

        if (source == destination) {
            System.out.println(
                "Impossible de transferer vers le meme compte."
            );
            return false;
        }

        if (montant <= 0) {
            System.out.println("Montant invalide !");
            return false;
        }

        if (source.getSolde() < montant) {
            System.out.println("Solde insuffisant !");
            return false;
        }

        // Retirer de la source
        boolean retraitEffectue = source.retirer(montant);

        if (!retraitEffectue) {
            return false;
        }

        // Ajouter au compte destination
        destination.deposer(montant);

        // Historique du transfert
        source.enregistrerTransfert(
            "Transfert vers le compte "
            + numeroDestination
            + " : -" + montant + " Ar"
        );

        destination.enregistrerTransfert(
            "Transfert depuis le compte "
            + numeroSource
            + " : +" + montant + " Ar"
        );

        System.out.println("Transfert effectue avec succes !");

        return true;
    }

    // Afficher les comptes avec un solde superieur
    public void afficherComptesSuperieurs(double montant) {

        for (Compte compte : comptes) {

            if (compte.getSolde() > montant) {
                compte.afficherInformations();
            }
        }
    }

    // Afficher l'historique
    public void afficherHistorique(int numero) {

        Compte compte = rechercherCompte(numero);

        if (compte == null) {
            System.out.println("Compte introuvable !");
            return;
        }

        compte.afficherHistorique();
    }
}
