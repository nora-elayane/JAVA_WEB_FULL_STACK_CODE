package ex03_inscriptions_uniques;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestInscriptions {
    static void main(String[] args) {
        Set<String> inscriptions = new HashSet<>() ;
        int added = 0 ;
        int notAdded = 0 ;
        List<String> liste = new ArrayList<>(List.of("aya@mail.ma", "omar@mail.ma", "aya@mail.ma", "salma@mail.ma", "omar@mail.ma")) ;
        for(String elem : liste) {
        if (inscriptions.add(elem)) {
            added++;
        } else {
            notAdded++;
        }}
        System.out.println("added : " + added);
        System.out.println("not added " +  notAdded);
        System.out.println(inscriptions.contains("omar@mail.ma")); ;
        inscriptions.remove("omar@mail.ma") ;
        System.out.println(inscriptions.contains("omar@mail.ma")); ;
    }
}
