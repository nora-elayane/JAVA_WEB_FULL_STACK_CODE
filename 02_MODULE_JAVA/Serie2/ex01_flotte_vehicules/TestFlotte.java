package ex01_flotte_vehicules;

public class TestFlotte {
    static void main(String[] args) {
        CamionFrigo f1 = new CamionFrigo("Volvo" , 2022 , 12.5 , -18);
        System.out.println(f1.afficher());
        System.out.println(f1.charger());
        System.out.println(f1.refroidire());
        Vehicule v1 = f1 ;
        System.out.println(v1.afficher());

    }
}