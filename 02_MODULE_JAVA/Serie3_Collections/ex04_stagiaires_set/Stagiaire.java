package ex04_stagiaires_set;

import java.util.Objects;

public class Stagiaire {
    private String matricule ;
    private String nom ;
    public Stagiaire(String matricule , String nom) {
        this.matricule = matricule ;
        this.nom = nom ;
    }
    public String toString() {
        return matricule + " " + nom ;
    }
    public String getMatricule() {
        return matricule ;
    }


    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true ;
        if(!(obj instanceof Stagiaire)) return false ;
        return this.matricule.equals(((Stagiaire) obj).getMatricule()) ;

    }

    @Override
    public int hashCode() {
        return Objects.hash(matricule) ;
    }
}
