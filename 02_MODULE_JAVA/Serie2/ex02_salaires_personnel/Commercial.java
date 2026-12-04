package ex02_salaires_personnel;

public class Commercial extends Employe {
    private double ventes ;
    public Commercial (String nom , double salaireBase , double ventes) {
        super(nom , salaireBase) ;
        this.ventes = ventes ;
    }
    public double calculerSalaire() {
        return super.calculerSalaire() + 0.05 * ventes ;
    }
    public double calculerSalaire(double prime) {
        return  this.calculerSalaire() + prime ;
    }
}
