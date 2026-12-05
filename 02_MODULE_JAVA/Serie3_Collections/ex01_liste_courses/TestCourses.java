package ex01_liste_courses;
import java.util.ArrayList ;
public class TestCourses {
    static void main(String[] args) {
                ArrayList<String> course = new ArrayList<>() ;
                course.add("Lait") ;
                course.add("Pain") ;
                course.add("Pain") ;
                course.add("The") ;
                course.forEach(System.out::println) ;
                System.out.println(course.size());
                System.out.println(course.get(1));
                System.out.println("----------------------");
                course.set(3 , "caffe") ;
                course.forEach(System.out::println) ;
                System.out.println("---------------------------");
                course.remove(0) ;
                System.out.println(course.contains("lait"));

    }
}
