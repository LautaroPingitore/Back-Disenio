package models.dtos.validadores;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import models.dtos.validadores.impl.EnumNombreValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EnumNombreValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEnumNombre {
    String message() default "El valor no pertenece a los valores permitidos del enum";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    Class<? extends Enum<?>> enumClass();  // El enum que se validará
}
