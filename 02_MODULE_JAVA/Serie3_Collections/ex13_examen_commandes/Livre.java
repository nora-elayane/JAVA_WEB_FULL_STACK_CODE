package ex13_examen_commandes;

import java.util.List;

public class Livre  extends Produit{
    public Livre(String code , double prixHT , int stock) {
        super( code ,  prixHT ,  stock) ;
    }

    @Override
    public double tauxTVA() {
        return 0 ;
    }
}
