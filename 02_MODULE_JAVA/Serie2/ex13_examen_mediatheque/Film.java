package ex13_examen_mediatheque;

public class Film extends Media{
    public Film(String titre , boolean disponible) {
        super(titre , disponible) ;
    }
    public int dureePret() {
        return 7  ;
    }
}
