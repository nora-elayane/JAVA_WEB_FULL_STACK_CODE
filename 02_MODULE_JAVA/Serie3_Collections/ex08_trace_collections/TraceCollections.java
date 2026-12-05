package ex08_trace_collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

    public class TraceCollections {
        public static void main(String[] args) {
            ArrayList<String> liste = new ArrayList<>();
            HashSet<String> ensemble = new HashSet<>();
            HashMap<String, Integer> map = new HashMap<>();
            String[] villes = {"Fes", "Rabat", "Fes", "Agadir", "Fes"};
            for (String v : villes) {
                liste.add(v);
                ensemble.add(v);
                map.put(v, liste.size());
            }
            System.out.println(liste.size());
            System.out.println(ensemble.size());
            System.out.println(map.get("Fes"));
            System.out.println(liste.indexOf("Fes"));
            liste.remove("Fes");
            System.out.println(liste.get(0));
            System.out.println(map.containsKey("Oujda"));
        }

}
