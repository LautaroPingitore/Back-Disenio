package models.dtos.validadores;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AlMenosUnCampoNoNuloValidator.class)
public @interface AlMenosUnAtributo {
    String message() default "Al menos un campo debe estar presente";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String[] campos() default {};
}