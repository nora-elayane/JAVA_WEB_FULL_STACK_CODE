package ex11_boite_paire;

public class TestGenerique {
    static void main(String[] args) {
        Boite<Integer> b1 = new Boite() ;
        System.out.println(b1.estVide());
        b1.ajouter(42) ;
        BoiteTexte b2 = new BoiteTexte("Bonjour") ;
        Paire<String , Double> b3 = new Paire<>("Java" , 15.5) ;
        System.out.println(b1.getContenu());
        System.out.println(b1.estVide());
        System.out.println(b2.longueur());
        b3.afficherPaire();
    }
}
