package ex06_centre_formation;

public class Centre {
    private String ville ;
    public Centre(String ville) {
        this.ville = ville ;
    }
    class Salle {
        int numero ;
        public Salle(int numero){
            this.numero = numero ;
        }
        String adresse(){
            return ville ;
        }
    }

    static class Reglement {
         int maxAbsences = 5 ;
    }
}
