package ex02_salaires_personnel;

public class TestSalaires {
    static void main(String[] args) {
        Employe[] emp = new Employe[2] ;
        emp[0] = new Employe("Salma" , 5000) ;
        emp[1] = new Commercial("Yassine" , 4000 , 30000) ;
            Commercial c1 = new Commercial("Imane" , 4000 , 10000) ;
        for(Employe p : emp) {
            System.out.println(p.calculerSalaire());
        }
        System.out.println(c1.calculerSalaire(700));
    }
}