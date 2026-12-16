
import java.util.ArrayList;
import java.util.List;

// Classe abstraite
abstract class Compte {

    private int numero;
    private String titulaire;
    private double solde;

    private List<String> historique = new ArrayList<>();

    // Constructeur
    public Compte(int numero, String titulaire, double solde) {

        if (numero <= 0) {
            throw new IllegalArgumentException(
                "Le numero doit etre positif."
            );
        }

        if (titulaire == null || titulaire.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Le titulaire est obligatoire."
            );
        }

        if (solde < 0) {
            throw new IllegalArgumentException(
                "Le solde ne peut pas etre negatif."
            );
        }

        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;

        historique.add("Ouverture du compte : " + solde + " Ar");
    }

    // Getter
    public int getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    // Depot
    public void deposer(double montant) {

        if (montant <= 0) {
            System.out.println("Montant invalide !");
            return;
        }

        solde += montant;

        historique.add("Depot : +" + montant + " Ar");

        System.out.println("Depot effectue avec succes !");
    }

    // Retrait
    public boolean retirer(double montant) {

        if (montant <= 0) {
            System.out.println("Montant invalide !");
            return false;
        }

        if (montant > solde) {
            System.out.println("Solde insuffisant !");
            return false;
        }

        solde -= montant;

        historique.add("Retrait : -" + montant + " Ar");

        System.out.println("Retrait effectue avec succes !");

        return true;
    }

    // Methode abstraite
    public abstract void afficherInformations();

    // Historique
    public void afficherHistorique() {

        System.out.println("\n--- Historique du compte ---");

        for (String operation : historique) {
            System.out.println(operation);
        }
    }

    // Methode pour enregistrer un transfert
    public void enregistrerTransfert(String operation) {
        historique.add(operation);
    }

    // Methode protegee pour modifier le solde
    protected void modifierSolde(double montant) {
        solde += montant;
    }
}


// Classe CompteEpargne
class CompteEpargne extends Compte {

    private double tauxInteret;

    public CompteEpargne(
        int numero,
        String titulaire,
        double solde,
        double tauxInteret
    ) {
        super(numero, titulaire, solde);

        if (tauxInteret < 0) {
            throw new IllegalArgumentException(
                "Le taux ne peut pas etre negatif."
            );
        }

        this.tauxInteret = tauxInteret;
    }

    public double getTauxInteret() {
        return tauxInteret;
    }

    // Calcul des interets
    public void calculerInteret() {

        double interet = getSolde() * tauxInteret / 100;

        modifierSolde(interet);

        enregistrerTransfert(
            "Interet : +" + interet + " Ar"
        );

        System.out.println(
            "Interet ajoute : " + interet + " Ar"
        );

        System.out.println(
            "Nouveau solde : " + getSolde() + " Ar"
        );
    }

    // Polymorphisme
    @Override
    public void afficherInformations() {

        System.out.println("\n--- Compte Epargne ---");

        System.out.println("Numero : " + getNumero());
        System.out.println("Titulaire : " + getTitulaire());
        System.out.println("Solde : " + getSolde() + " Ar");
        System.out.println("Taux : " + tauxInteret + " %");
    }
}

class CompteCourant extends Compte {

    public CompteCourant(
        int numero,
        String titulaire,
        double solde
    ) {
        super(numero, titulaire, solde);
    }

    @Override
    public void afficherInformations() {

        System.out.println("\n--- Compte Courant ---");

        System.out.println("Numero : " + getNumero());
        System.out.println("Titulaire : " + getTitulaire());
        System.out.println("Solde : " + getSolde() + " Ar");
    }
}

