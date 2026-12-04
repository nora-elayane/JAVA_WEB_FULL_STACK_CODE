public class CompteBancaire {
    private int numero ;
    private double solde ;

    public CompteBancaire(int numero , double solde ) {
        this.numero = numero ;
        this.solde = solde ;
    }

    public boolean deposer( double montant) {
        if(montant > 0 ){
            this.solde += montant ;
            return true ;
        }else{
            System.out.println("montant invalid");
            return false ;
        }
    }
    public boolean retirer (double montant) {
        if(this.solde >= montant && montant > 0) {
            this.solde -= montant ;
            return true ;
        }else{
            System.out.println("solde insuffisant");
            return false ;
        }
    }

    public double afficherSolde() {
        return this.solde  ;
    }
}