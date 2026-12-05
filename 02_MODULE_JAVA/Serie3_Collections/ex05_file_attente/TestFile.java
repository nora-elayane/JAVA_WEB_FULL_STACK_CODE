package ex05_file_attente;

import java.util.LinkedList;

public class TestFile {
    static void main(String[] args) {
        LinkedList<String> rend = new LinkedList<>() ;
        rend.add("Karim") ;
        rend.add("Nadia") ;
        rend.add("Hamza") ;
        rend.addFirst("Urgent");
        rend.forEach(System.out::println) ;
        for(int i = 0 ; i < rend.size() - 1 ; i++) {
            rend.removeFirst() ;
        }
        System.out.println(rend.getFirst());
        rend.removeFirst() ;
        System.out.println(rend.isEmpty());
        rend.forEach(System.out::println) ;
    }
}
