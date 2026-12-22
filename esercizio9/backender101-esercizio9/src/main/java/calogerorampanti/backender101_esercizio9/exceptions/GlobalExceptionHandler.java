package calogerorampanti.backender101_esercizio9.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({CustomerNotFoundException.class, AccountNotFoundException.class, TransactionsNotFoundException.class})
    public ResponseEntity<String> handleNotFoundExceptions(RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(e.getMessage());
    }

    @ExceptionHandler({CustomerAlreadyExistsException.class, UsernameAlreadyExistsException.class})
    public ResponseEntity<String> handleConflictExceptions(RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(e.getMessage());
    }

    @ExceptionHandler({AccountBalanceTooHighException.class, AccountBalanceTooLowException.class})
    public ResponseEntity<String> handleUnprocessableEntityExceptions(RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_CONTENT)
                .body(e.getMessage());
    }

    @ExceptionHandler(AccessToAccountBalanceDeniedException.class)
    public ResponseEntity<String> handleForbiddenExceptions(RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(e.getMessage());
    }

    // Exception handler per la validazione dei PathVariable UUID
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch(MethodArgumentTypeMismatchException e) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Parameter " + e.getName() + " must be a valid UUID");
    }

    // Exception handler per la validazione dei BigDecimal
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgument(MethodArgumentNotValidException e) {

        FieldError fieldError = e.getBindingResult().getFieldError();
        assert fieldError != null;
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(fieldError.getDefaultMessage());
    }

    // Exception handler per la validazione degli UUID nei RequestBody
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleMessageNotReadable(HttpMessageNotReadableException e) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
    }

    // Exception handler per username o password sbagliati
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<String> handleBadCredentialsException(BadCredentialsException e) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }
}
