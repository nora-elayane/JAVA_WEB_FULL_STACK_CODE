package ex01_flotte_vehicules;

public class Camion extends Vehicule {
    private double charge ;
    public Camion(String marque , int annee , double charge) {
        super(marque , annee) ;
        this.charge = charge ;
    }
    public double charger(){
        return charge ;
    }
    public String afficher() {
       return super.afficher() + " charge : " + charge;
    }
}