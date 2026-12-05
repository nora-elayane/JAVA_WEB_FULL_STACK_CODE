package model;

public abstract class Document implements Empruntable {
    private final int id ;
    private final String title ;
    private final String auteur ;
    private boolean disponbile = true ;

    public Document(int id , String title , String auteur ) {
        this.id = id ;
        this.title = title ;
        this.auteur = auteur ;
    }
    public static String getId() {
        return this.id ;
    }

    public String getTitle() {
        return this.title ;
    }

    public String getAuteur() {
        return this.auteur ;
    }

    public boolean isDisponile() {
        return disponbile ;
    }

    void setDisponile(boolean disponile) {
        this.disponbile = disponile ;
    }
}