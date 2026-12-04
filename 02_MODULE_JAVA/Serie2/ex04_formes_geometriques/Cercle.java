package ex04_formes_geometriques;

public class Cercle extends Forme{
    private double r ;
    public Cercle(String name , double r) {
        super(name) ;
        this.r = r ;
    }

    public double aire() {
        return r * r * 3.14 ;
    }
}
