public class Rectangle {
    private double width  ;
    private double height ;
    private static int compteur = 0 ;

    public Rectangle( double width , double height) {
        this.width = width ;
        this.height = height ;
        Rectangle.compteur++ ;
    }
    public double aire() {
        return height * width ;
    }
    public static int getCompteur(){
        return compteur ;
    }
    public double perimetre() {
       return  (width + height) * 2 ;
    }
    public boolean estCarre() {
        return width == height ;
    }
    public static void main (String[] args) {

    }
}