package ex06_stock_magasin;

import java.util.HashMap;
import java.util.Map;

public class TestStock {
    static void main(String[] args) {
        Map<String , Integer> produits = new HashMap<>() ;
        produits.put("Clavier" , 10) ;
        produits.put("Souris" , 25) ;
        produits.put("Ecran" , 4) ;
        produits.put("Clavier" , 7) ;
        if(produits.containsKey("Souris")){
             produits.put("Souris" , produits.get("Souris") - 5) ;
        }
        produits.remove("Ecran") ;
        System.out.println("clavier : "  + produits.get("Clavier")) ;
        System.out.println("Souris : "  + produits.get("Souris")) ;
        System.out.println("Ecran : "  + produits.get("Ecran")) ;
        System.out.println("total produits  : " + produits.size());
        int somme = 0 ;
        for(int elem : produits.values()) {
            somme += elem ;
        }
        System.out.println("total : " + somme);


    }
}
