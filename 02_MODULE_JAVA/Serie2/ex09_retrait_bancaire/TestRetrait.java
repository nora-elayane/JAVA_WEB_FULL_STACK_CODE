package ex09_retrait_bancaire;

public class TestRetrait {
    static void main(String[] args) {
        Compte c1 = new Compte(1000) ;
        double[] essais = {300 , 900 , -50} ;
        for(double m : essais){
        try{
        c1.retirer(m) ;
        System.out.println(c1.getSolde());
    }catch(SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }}
    }
}
