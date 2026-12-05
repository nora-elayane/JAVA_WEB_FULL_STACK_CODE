package ex02_piege_remove;
import java.util.ArrayList ;
import java.util.List;

public class TestRemove {
    static void main(String[] args) {
        ArrayList<Integer> notes = new ArrayList<>() ;
        notes.add(12) ;
        notes.add(8) ;
        notes.add(15) ;
        notes.add(1) ;
        notes.add(18);
        int rem = notes.remove(1) ;
        System.out.println(rem);
        notes.remove(Integer.valueOf(1)) ;
        System.out.println(notes);
        notes.forEach(System.out::println) ;
        List<Integer> nouv = notes.stream().filter(e -> e >= 15).toList() ;
        System.out.println("-----------------------");
        nouv.forEach(System.out::println) ;
        System.out.println("------------------------");

    }

}
