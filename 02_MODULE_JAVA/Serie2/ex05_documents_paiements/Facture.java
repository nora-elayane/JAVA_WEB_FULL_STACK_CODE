package ex05_documents_paiements;

public class Facture implements Facturable{
    private String ref ;
    private double montantHT ;
    public Facture(String ref , double montantHT) {
        this.ref = ref ;
        this.montantHT = montantHT ;
    }
    public double montant() {
        return montantHT * 1.2 ;
    }

    @Override
    public void imprimer() {
        System.out.println("facture de ref : " + ref + " TTC : " + montant());
    }
}
