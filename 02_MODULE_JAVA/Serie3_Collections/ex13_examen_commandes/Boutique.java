package ex13_examen_commandes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Boutique {
    private Map<String , Produit> boutique = new HashMap<>();
    private List<String> journal = new ArrayList<>() ;
    private double total = 0 ;

    public void ajouter( String elem , Produit p) {
        boutique.put(elem , p) ;
    }

    public  double getTotal() {
        return total;
    }

    public List<String> getJournal() {
        return journal;
    }

    public double  commander(String code , int quantity) throws IllegalArgumentException {
        if(! boutique.containsKey(code)) throw new IllegalArgumentException("produitnon non trouvé") ;
        boutique.get(code).retirer(quantity);
        journal.add(code + " : " + quantity) ;
        total += boutique.get(code).prixTTC() * quantity ;
        return boutique.get(code).prixTTC() * quantity ;
    }

    public void reptures() {
        boutique.keySet().stream().filter((e )-> boutique.get(e).getStock() == 0 ).sorted().forEach(System.out::println);
    }

}
