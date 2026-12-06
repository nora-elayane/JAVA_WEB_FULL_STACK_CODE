package ex13_examen_commandes;

import java.util.HashMap;
import java.util.Map;

public class TestBoutique {
    static void main(String[] args) {
        Boutique b1 = new Boutique() ;
        b1.ajouter("L1" , new Livre("L1" , 80 , 5));
        b1.ajouter("M1" , new Materiel("M1" , 100 , 2));
        System.out.println(b1.commander("L1" ,  2) );
        System.out.println(b1.commander("M1" ,  2) );
        try{
            System.out.println(b1.commander("M1" ,  1) );

        }catch(StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(b1.commander("X9" ,  1) );

        }catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        b1.reptures();

        System.out.println("total : " + b1.getTotal() );
        System.out.println(b1.getJournal());
    }
}
