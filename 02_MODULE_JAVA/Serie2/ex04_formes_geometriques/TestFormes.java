package ex04_formes_geometriques ;
public class TestFormes {
    static void main(String[] args) {

        Rectangle r1 = new Rectangle("rectangle 1" , 4  , 5) ;
        Rectangle r2 = new Rectangle("rectangle 2" , 2 , 2) ;
        Cercle c1 = new Cercle("cercle 1 " , 3) ;

        System.out.println(r1.aire());
        System.out.println(r2.aire());
        System.out.println(c1.aire());

        Forme[] forms = {r1 , r2 , c1} ;
        Forme max = plusGrande(forms) ;
        System.out.println(max.aire());
        plusGrande(forms).afficher();

    }

    static Forme plusGrande(Forme[] forms) {
        Forme max = forms[0] ;
        for(Forme f : forms) {
            if(f.aire() > max.aire()) {
                max = f ;
            }
        }
        return max ;
    }
}