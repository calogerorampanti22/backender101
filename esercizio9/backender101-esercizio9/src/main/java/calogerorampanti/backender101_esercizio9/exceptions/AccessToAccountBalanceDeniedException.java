package calogerorampanti.backender101_esercizio9.exceptions;

public class AccessToAccountBalanceDeniedException extends RuntimeException {
    public AccessToAccountBalanceDeniedException(String message) {
        super(message);
    }
}
