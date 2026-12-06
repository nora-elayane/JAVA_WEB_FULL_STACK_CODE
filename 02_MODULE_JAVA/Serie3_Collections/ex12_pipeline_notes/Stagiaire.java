package ex12_pipeline_notes;

public class Stagiaire {
    private String nom ;
    private double moyenne ;
    public Stagiaire(String nom , double moyenne) {
        this.nom = nom ;
        this.moyenne = moyenne ;
    }
    public String getNom() {
        return nom ;
    }

    public double getMoyenne() {
        return moyenne;
    }

    @Override
    public String toString() {
        return getNom() + " : " + getMoyenne() ;
    }
}
