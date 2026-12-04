public class Main {
    public static void main(String[] args) {
//        Personne p1 = new Personne("Nora" , "Elayane" , 22) ;
//        Personne p2 = new Personne("ziad" , "Elayane" , 22) ;
//        System.out.println(p1);
//        System.out.println(p2);
//        System.out.println(p1.equals(p2));
//        System.out.println(p1.hashCode());
//        System.out.println(p2.hashCode());
//
//
//        Rectangle r1 = new Rectangle(10 , 23) ;
//        Rectangle r2 = new Rectangle(17 , 2) ;
//        Rectangle r3 = new Rectangle(1 , 3) ;
//        Rectangle r4 = new Rectangle(5 , 5) ;
//        Rectangle r5 = new Rectangle(34 , 10) ;
//
//        Rectangle[] r = {r1 , r2 , r3 , r4 , r5} ;
//        double max= r[0].aire() ;
//        Rectangle grand = r[0] ;
//        for(Rectangle elem : r) {
//            if(elem.aire() > max ) {
//                max = elem.aire(); ;
//                grand = elem ;
//            }
//        }
//        System.out.println(grand + " : " + max);
//        System.out.println(Rectangle.getCompteur());

//        Livre l1 = new Livre("clean code" , "Nora elayane" , "IDGS345d" , true) ;
//        l1.emprunter();
//        l1.emprunter();
//        l1.rendre();
//        l1.rendre();
        CompteBancaire c1 = new CompteBancaire(234 , 300) ;
        System.out.println(c1.afficherSolde()) ;
        c1.retirer(400) ;
        c1.deposer(0) ;
        c1.retirer(300) ;
        System.out.println(c1.afficherSolde()) ;
        c1.deposer(1000) ;
        System.out.println(c1.afficherSolde()) ;
    }
}