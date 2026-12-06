package ex13_examen_commandes;

public class Materiel extends Produit{
    public Materiel(String code , double prixHT , int stock) {
        super( code ,  prixHT ,  stock) ;
    }

    @Override
    public double tauxTVA() {
        return 0.2 ;
    }
}
