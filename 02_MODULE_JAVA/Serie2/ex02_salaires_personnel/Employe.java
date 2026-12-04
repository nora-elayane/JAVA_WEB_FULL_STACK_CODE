package ex02_salaires_personnel;
public class Employe {
    private String nom ;
    private double salaireBase ;
    public Employe(String nom , double salaireBase) {
        this.nom = nom ;
        this.salaireBase = salaireBase ;
    }

    public double calculerSalaire() {
        return salaireBase ;
    }

    public void afficher() {
        System.out.println("nom d'employé : " + nom + " salaire de base: " + salaireBase);
    }
}
