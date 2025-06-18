package models.dtos.validadores;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AlMenosUnCampoNoNuloValidator.class)
@Documented
public @interface AlMenosUnAtributo {
    String message() default "Al menos un campo debe estar presente";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String[] campos() default {};
}