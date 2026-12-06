package ex11_lambda_filtrage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TestLambda {

    static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("salma" , "omar" , "aya" , "mehdi" , "sara" )) ;
        List<String> comanceS = names.stream().filter(e->e.startsWith("s")).toList() ;
        List<String> majuscule = names.stream().map(e-> e.toUpperCase(Locale.ROOT)).toList() ;
        List<Integer> longeures = names.stream().map(e->e.length()).toList() ;
        System.out.println(names);
        System.out.println(comanceS);
        System.out.println(majuscule);
        System.out.println(longeures);
        names.forEach(e->{if(e.length() > 4) System.out.println(e);});
    }
}
