package ex04_stagiaires_set;

import java.util.HashSet;
import java.util.Set;

public class TestEgalite {
    static void main(String[] args) {
        Set<Stagiaire> stg = new HashSet<>() ;
        Stagiaire s1 = new Stagiaire( "S01" , "Aya") ;
        Stagiaire s2 = new Stagiaire( "S01" , "Aya") ;
        Stagiaire s3 = new Stagiaire( "S02" , "Omar") ;

        System.out.println(stg.add(s1)) ;
        System.out.println(stg.add(s2)) ;
        System.out.println(stg.add(s3)) ;

        System.out.println(stg.size());
        System.out.println(stg.contains(new Stagiaire("S02" , " ")));
    }

}
