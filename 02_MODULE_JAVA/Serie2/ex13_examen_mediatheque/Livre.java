package ex13_examen_mediatheque ;
public class Livre extends Media  {
    public int dureePret() {
        return 21 ;
    }
    public Livre(String titre , boolean disponible) {
        super(titre , disponible) ;
    }


}
