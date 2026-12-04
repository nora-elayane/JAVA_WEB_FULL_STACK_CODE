package ex01_flotte_vehicules;

public class Vehicule {
    private String marque ;
    private int annee ;

    public Vehicule(String marque  , int annee ){
        this.marque  = marque ;
        this.annee = annee ;
    }
    public String afficher() {
        return "marque  : " + marque + " année : " + annee;
    }
}