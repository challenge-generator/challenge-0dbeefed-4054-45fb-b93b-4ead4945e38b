// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.outbound;

import domain.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class TransactionErrorMapper {

    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<ErrorResponse> mapNotFoundException(
            TransactionNotFoundException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> mapValidationException(
            ValidationException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> mapGenericException(
            Exception ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    public static class TransactionNotFoundException extends RuntimeException {
        public TransactionNotFoundException(String message) {
            super(message);
        }
    }

    public static class ValidationException extends RuntimeException {
        public ValidationException(String message) {
            super(message);
        }
    }
}