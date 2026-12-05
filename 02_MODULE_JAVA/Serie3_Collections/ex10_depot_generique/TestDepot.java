package ex10_depot_generique;

public class TestDepot {
    static void main(String[] args) {
        Depot<Module> depot = new Depot<>() ;
        depot.ajouter(new Module(203 , "java")) ;
        depot.ajouter(new Module(205 , "Données")) ;
        depot.ajouter(new Module(203 , "autre")) ;
        System.out.println(depot.trouver(205));
        depot.supprimer(203);
        depot.tous();

    }
}
