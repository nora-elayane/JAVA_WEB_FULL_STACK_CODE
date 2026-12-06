package ex13_examen_commandes;

public class StockInsuffisantException extends RuntimeException{
    public StockInsuffisantException(String message) {
        super(message) ;
    }
}
