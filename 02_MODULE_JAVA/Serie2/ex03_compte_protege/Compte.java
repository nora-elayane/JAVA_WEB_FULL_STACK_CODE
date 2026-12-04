package ex03_compte_protege;
public class Compte{
    private final int numero ;
    protected double solde ;

    public Compte(int numero , double solde) {
        this.numero = numero ;
        this.solde = solde ;
    }

    public final int getNumero() {
        return numero ;
    }

    public void aficher() {
        System.out.println(this.numero + " " + solde );
    }

}