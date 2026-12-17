package calogerorampanti.backender101_esercizio9.exceptions;

public class AccountBalanceTooLowException extends RuntimeException {
    public AccountBalanceTooLowException(String message) {
        super(message);
    }
}
