package ex12_calculs_generiques;

import java.util.ArrayList;
import java.util.List;

public class TestCalculs{
    void main() {
        Integer[] tab = {10 , 45 , 34 , 21} ;
        List<Double> t = new ArrayList<Double>()  ;
        List<Integer> t2 = new ArrayList<Integer>() ;
        t2.add(30) ;
        t2.add(56) ;
        t2.add(67) ;
        t.add(20.5) ;
        t.add(10.6) ;
        t.add(34.8) ;
        System.out.println(somme(t));
        System.out.println("------------------------");
        System.out.println(somme(t2));
        System.out.println("------------------------") ;
        String[] tab2 = {"Nora" , "Elayane" , "Ziad" , "Adam"} ;
        afficherTableau(tab);
        afficherTableau(tab2);
    }

   public static <T>  void  afficherTableau(T[] tab) {
        for(T elem : tab){
            System.out.println(elem);
        }
    }
     public static <T extends Number> double somme(List<T> liste){
          double somme =  0 ;
         for(T elem : liste) {
              somme +=  elem.doubleValue() ;
        }
        return somme ;
     }
     public static void remplire(List<? super Integer> liste) {
        for(int i = 1 ; i <= 3 ; i++) {
            liste.add(i) ;
         }
     }
}
