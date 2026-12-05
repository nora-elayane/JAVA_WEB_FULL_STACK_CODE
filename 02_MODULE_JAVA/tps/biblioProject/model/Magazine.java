package model ;
public class Magazine extends Document {
    private int numero ;
    public Magazine(int id , String title , String auteur , int numero) {
        super(id , title , auteur) ;
        this.numero = numero ;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int dureeMaxJours() {
        return 7 ;
    }
}