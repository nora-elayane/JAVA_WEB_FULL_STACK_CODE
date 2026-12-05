package ex10_carnet_notes ;

public class NoteInvalideException extends RuntimeException {
    public NoteInvalideException(String message) {
        super(message) ;
    }
}