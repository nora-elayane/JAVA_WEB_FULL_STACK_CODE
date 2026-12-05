package ex09_annuaire_exceptions;

import java.util.HashMap;
import java.util.Map;

public class Annuaire {
    private Map<String , Integer> annuaire = new HashMap<>() ;

    public void ajouter(String name , int num) throws IllegalArgumentException{
        if(annuaire.containsKey(name)) throw new IllegalArgumentException("nom deja ajouté !!") ;
        annuaire.put(name , num) ;
    }
    public void chercher(String name) throws ContactIntrouvableException {
        if(!annuaire.containsKey(name)) throw new ContactIntrouvableException("non trouvé") ;
        System.out.println("name : " + name + " tel : " + annuaire.get(name));

    }

}
