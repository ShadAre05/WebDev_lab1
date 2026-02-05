package lt.webdev.currency.advice;

import jakarta.validation.ConstraintViolationException;
import lt.webdev.currency.exception.*;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    // 404
    @ExceptionHandler(RateNotFoundException.class)
    public ResponseEntity<String> handleNotFound(RateNotFoundException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    // 409
    @ExceptionHandler(RateAlreadyExistsException.class)
    public ResponseEntity<String> handleConflict(RateAlreadyExistsException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> handleConstraintViolation(ConstraintViolationException ex) {
        StringBuilder sb = new StringBuilder("Constraint violation: ");
        ex.getConstraintViolations().forEach(v -> sb.append(v.getPropertyPath()).append(" -> ").append(v.getMessage()).append("; "));
        return ResponseEntity.badRequest().body(sb.toString());
    }
}
