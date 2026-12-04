public class Technicien extends Employe {
    private int supHours ;
    public Technicien(String nom , double salaire , int supHours) {
        super(nom , salaire) ;
        this.supHours = supHours ;
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + supHours * 80;
    }
}