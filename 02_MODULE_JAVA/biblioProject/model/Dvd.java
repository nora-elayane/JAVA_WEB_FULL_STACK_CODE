package model ;
public class Dvd extends Document {
    private int durreMinutes ;
    public Dvd(int id , String title , String auteur , int durreMinutes) {
        super(id , title , auteur) ;
        this.durreMinutes = durreMinutes ;
    }

    public int getDurreMinutes() {
        return durreMinutes;
    }

    public void setDurreMinutes(int durreMinutes) {
        this.durreMinutes = durreMinutes;
    }

    @Override
    public int dureeMaxJours() {
        return 5;
    }
}