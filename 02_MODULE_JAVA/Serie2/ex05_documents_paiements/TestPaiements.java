package ex05_documents_paiements;

public class TestPaiements {
    static void main(String[] args) {
        Imprimable[] imprimables = {new Facture("F01", 1000), new Rapport("Stage"), new Facture("F02", 500)};
        double total = 0 ;
        for(Imprimable p : imprimables) {
            if(p instanceof Payable){
                total += ((Payable) p).montant() ;
            }
            p.imprimer();
        }
        System.out.println("total : " + total);

    }
}