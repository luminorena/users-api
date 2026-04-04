package rest.api.exception;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import rest.api.model.error.ErrorResponseDto;

@RestControllerAdvice
@RequiredArgsConstructor
@Component
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserNotFound(UserNotFoundException e) {
        ErrorResponseDto error = new ErrorResponseDto(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(BadValidationException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationUser(BadValidationException e) {
        ErrorResponseDto error = new ErrorResponseDto(e.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(UpdateEntityException.class)
    public ResponseEntity<ErrorResponseDto> handleDuplicateRequest(UpdateEntityException e) {
        ErrorResponseDto error = new ErrorResponseDto(
                e.getMessage()
        );
        return ResponseEntity.status(409).body(error);
    }
}
