package lt.webdev.currency.controller;

import lt.webdev.currency.dto.CurrencyRateDTO;
import lt.webdev.currency.exception.RandomDeleteException;
import lt.webdev.currency.service.RateService;
import lt.webdev.currency.validation.ValidCategory;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rates")
@Validated
public class RateController {
    private final RateService service;

    public RateController(RateService service) {
        this.service = service;
    }

    // GET /rates?category=crypto
    @GetMapping
    public List<CurrencyRateDTO> getAll(
            @RequestParam(required = false)
            @ValidCategory  // custom
            String category) {

        List<CurrencyRateDTO> list = service.getAll();

        if (category == null) return list;

        return list.stream()
                .filter(r -> category.equals(r.getCategory()))
                .toList();
    }

    // GET /rates/{id}
    @GetMapping("/{id}")
    public CurrencyRateDTO getById(
            @PathVariable
            @Min(value = 1, message = "id must be >= 1")
            int id) {
        return service.getById(id);
    }

    // POST /rates
    @PostMapping
    public ResponseEntity<String> create(
            @RequestHeader("X-Client") String client,
            @Valid @RequestBody CurrencyRateDTO dto) {

        int id = service.create(dto);
        return ResponseEntity.ok("Created by client " + client + ", id=" + id);
    }

    // PUT /rates/{id}
    @PutMapping("/{id}")
    public ResponseEntity<String> update(
            @PathVariable @Min(1) int id,
            @Valid @RequestBody CurrencyRateDTO dto) {

        service.update(id, dto);
        return ResponseEntity.ok("Updated id=" + id);
    }

    // DELETE /rates/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable @Min(1) int id,
            @RequestHeader("X-Client") String client) {

        service.delete(id);
        return ResponseEntity.ok("Deleted by client " + client + ", id=" + id);
    }

    // Обработчик случайной ошибки удаления
    @ExceptionHandler(RandomDeleteException.class)
    public ResponseEntity<String> handleRandomDelete(RandomDeleteException ex) {
        return ResponseEntity.status(500)
                .body("Delete failed: " + ex.getMessage());
    }

    // Validation для DTO (@RequestBody)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(MethodArgumentNotValidException ex) {
        StringBuilder sb = new StringBuilder("Validation failed: ");
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> sb.append(err.getField())
                        .append(" -> ")
                        .append(err.getDefaultMessage())
                        .append("; "));
        return ResponseEntity.badRequest().body(sb.toString());
    }

    // Validation для PathVariable / RequestParam
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> handleConstraintViolation(ConstraintViolationException ex) {
        StringBuilder sb = new StringBuilder("Constraint violation: ");
        ex.getConstraintViolations()
                .forEach(v -> sb.append(v.getPropertyPath())
                        .append(" -> ")
                        .append(v.getMessage())
                        .append("; "));
        return ResponseEntity.badRequest().body(sb.toString());
    }
}
