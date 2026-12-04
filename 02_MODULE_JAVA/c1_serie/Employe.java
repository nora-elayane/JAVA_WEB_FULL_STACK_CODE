public class Employe {
    private  String nom ;
    private double salaire  ;

    public Employe(String nom , double salaire) {
        this.nom = nom ;
        this.salaire = salaire ;
    }
    public double calculerSalaire() {
        return salaire ;
    }
}