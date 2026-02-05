package lt.webdev.currency.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidCategoryValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCategory {
    String message() default "Category must contain only letters and not be empty";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}