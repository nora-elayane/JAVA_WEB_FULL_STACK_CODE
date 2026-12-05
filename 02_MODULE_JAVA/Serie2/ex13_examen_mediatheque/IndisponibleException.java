package ex13_examen_mediatheque;

public class IndisponibleException extends RuntimeException{
    public IndisponibleException(String message) {
        super(message) ;
    }
}