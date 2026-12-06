package ex12_pipeline_notes;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestPipeline {
    static void main(String[] args) {
        List<Stagiaire> stg = new ArrayList<>() ;
        stg.add(new Stagiaire("Aya" , 16.5)) ;
        stg.add(new Stagiaire("Omar" , 9)) ;
        stg.add(new Stagiaire("Reda" , 11.5)) ;
        stg.add(new Stagiaire("Imane" , 18)) ;
        stg.add(new Stagiaire("Salma" , 14)) ;
        System.out.println(stg);

        List<Stagiaire> admiMei = stg.stream().filter(e-> e.getMoyenne() >= 10).sorted(Comparator.comparingDouble(Stagiaire::getMoyenne).reversed()).limit(3).toList() ;
        System.out.println(admiMei);

        List<Integer> palier = stg.stream().map(e->(int) e.getMoyenne() / 5 * 5).distinct().sorted().toList() ;
        System.out.println(palier);
    }
}
