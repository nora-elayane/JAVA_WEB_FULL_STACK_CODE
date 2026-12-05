package ex13_examen_mediatheque;

import java.util.ArrayList;
import java.util.List;

public class Catalogue <T extends Media> {
    private ArrayList<T> catalogue  ;

    public void ajouter(T elem) {
       catalogue.add(elem) ;
    }

    public T chercher(String titre ) {
        for(T elem : catalogue) {
            if(elem.titre.equals(titre)) {
                return elem ;
            }
        }
        return null ;
    }

}
