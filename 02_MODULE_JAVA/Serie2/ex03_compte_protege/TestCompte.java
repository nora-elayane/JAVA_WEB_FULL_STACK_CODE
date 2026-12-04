package ex03_compte_protege;
public class TestCompte{
    static void main() {
        CompteEpargne c1 = new CompteEpargne(2345 , 2000 , 0.03) ;
        c1.ajouterInterests();
        c1.aficher();
    }
}