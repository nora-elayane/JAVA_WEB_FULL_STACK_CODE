package ex09_annuaire_exceptions;

public class ContactIntrouvableException extends RuntimeException{
    public ContactIntrouvableException(String message) {
        super(message) ;
    }
}
