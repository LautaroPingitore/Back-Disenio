package _exceptions.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import _exceptions.validators.impl.FechaFormatoValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FechaFormatoValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface FormatoFecha {
    String message() default "La fecha debe tener el formato DD/MM/YYYY";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}