package ex06_centre_formation;

import org.w3c.dom.ls.LSOutput;

public class TestCentre {
    static void main(String[] args) {
        Centre c1 = new Centre("Béni Mellal") ;
        Centre.Salle salle2 = c1.new Salle(12) ;
        Centre.Reglement r1 = new Centre.Reglement() ;
        System.out.println(salle2.adresse());

    }

}
