package ex09_retrait_bancaire;

public class Compte {
    private double solde ;
    public Compte(double solde ) {
        this.solde = solde ;
    }

    public double getSolde() {
        return solde;
    }

    public void retirer(double montant) throws SoldeInsuffisantException {
        if(montant > solde) throw new SoldeInsuffisantException("Solde insuffisant") ;
        if(montant <= 0) throw new IllegalArgumentException("valeur negatve") ;
            solde -=  montant ;
    }
}
