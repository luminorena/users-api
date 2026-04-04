package rest.api.exception;

public class UpdateEntityException extends RuntimeException{
    public UpdateEntityException(String message) {
        super(message);
    }

    public UpdateEntityException(String message, Throwable cause) {
        super(message, cause);
    }
}
