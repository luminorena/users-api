package rest.api.exception;

public class BadValidationException extends RuntimeException  {
    public BadValidationException(String message) {
        super(message);
    }
}
