package ex10_depot_generique;

import java.util.ArrayList;
import java.util.List;

public class Depot <T extends Identifiable>{
    private List<T> dep = new ArrayList<T>() ;

    public void ajouter(T elem) {
       for(T el : dep) {
           if(el.getId() == elem.getId()) return ;
           dep.add(elem) ;
       }
    }

    public boolean trouver(int id ) {
        for(T elem : dep) {
            if(elem.getId() == id) return true ;
        }
        return  false ;
    }
    public void supprimer(int id) {
        dep = dep.stream().filter(n-> n.getId() != id).toList() ;
    }
    public void tous() {
        dep.forEach(e-> System.out.println(e.getId()));
    }

}
