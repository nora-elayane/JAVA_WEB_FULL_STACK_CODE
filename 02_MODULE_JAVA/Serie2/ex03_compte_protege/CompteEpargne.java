package ex03_compte_protege;

public final class CompteEpargne extends Compte {
    private double taux ;
    public CompteEpargne(int numero , double solde , double taux) {
        super(numero , solde) ;
        this.taux = taux ;
    }
    public void ajouterInterests() {
        solde+=   this.solde * taux ;
    }
}