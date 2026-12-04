package ex07_bibliotheque_packages.bibliotheque.modele;

public class Livre {
    private String titre ;
    private String auteur ;
    public Livre(String titre , String auteur){
        this.titre = titre ;
        this.auteur = auteur ;
    }
    public void decrire() {
        System.out.println("titre : " + titre + " auteur : " + auteur );
    }
}
