package lt.webdev.currency.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CurrencyCodeValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface CurrencyCode {
    String message() default "Currency code must be 3 uppercase letters";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
