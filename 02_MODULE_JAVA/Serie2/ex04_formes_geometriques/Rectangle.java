package ex04_formes_geometriques;

public class Rectangle extends Forme{
    private double l ;
    private double L ;

    public Rectangle (String name , double l , double L) {
        super(name) ;
        this.l = l ;
        this.L = L ;
    }

    public double aire() {
        return l * L ;
    }
}
