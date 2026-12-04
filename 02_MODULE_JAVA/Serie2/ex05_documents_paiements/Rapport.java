package ex05_documents_paiements;

public class Rapport implements Imprimable{
    private  String titre ;
    public Rapport(String titre) {
        this.titre = titre ;
    }

    @Override
    public void imprimer() {
        System.out.println("rapport de titre : " + titre);
    }
}
