package model ;
public class Livre extends Document {
    private int nbPages ;
    private String ISBN ;
    public Livre(int id , String title , String auteur , int nbPages , String ISBN) {
        super(id , title , auteur) ;
        this.nbPages = nbPages ;
        this.ISBN = ISBN ;
    }

    public int getNbPages() {
        return nbPages;
    }

    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int dureeMaxJours() {
        return 21 ;
    }
}