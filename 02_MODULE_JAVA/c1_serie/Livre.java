public class Livre {
    private String titre ;
    private String auteur ;
    private String isbn ;
    private boolean disponible = true ;

    public Livre(String titre , String auteur , String isbn , boolean disponible) {
        this.titre = titre ;
        this.auteur = auteur ;
        this.disponible = disponible ;
        this.isbn = isbn ;
    }

    public void emprunter() {
        if(this.disponible) {
            this.disponible = false ;
            System.out.println(this.titre + " emprunté avec succé");
        }else{
            System.out.println(this.titre + " pas disponible");
        }
    }
    public void rendre() {
        if(!this.disponible) {
            this.disponible = true ;
            System.out.println(titre + " rendu ");
        }else{
            System.out.println(titre + " deja rendu !!");
        }
    }
}