package ex01_flotte_vehicules;

public class CamionFrigo extends Camion {
    private int temperature ;
    public CamionFrigo(String marque , int annee , double charge , int temperature) {
        super(marque , annee , charge ) ;
        this.temperature = temperature ;
    }

    public int refroidire(){
        return temperature ;
    }
    public String afficher() {
      return  super.afficher() + " temperature : " + temperature ;
    }
}
