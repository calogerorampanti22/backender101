package calogerorampanti.backender101_esercizio9.exceptions;

public class AccountBalanceTooHighException extends RuntimeException {
    public AccountBalanceTooHighException(String message) {
        super(message);
    }
}
