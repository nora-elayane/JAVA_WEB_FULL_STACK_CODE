package ex09_annuaire_exceptions;

public class TestAnnuaire {
    static void main(String[] args) {
        Annuaire an1 = new Annuaire() ;
        try {
            an1.ajouter("Imane", 666901311);
            an1.ajouter("Imane", 666905611);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            an1.chercher("Imane");
        }catch (ContactIntrouvableException e) {
            System.out.println(e.getMessage());
        }finally {
            System.out.println(" Recherche terminée ");
        }
        try{
            an1.chercher("Reda");
        }catch (ContactIntrouvableException e) {
            System.out.println(e.getMessage());
        }finally {
            System.out.println(" Recherche terminée ");
        }

    }
}
