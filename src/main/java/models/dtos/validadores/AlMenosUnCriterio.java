package models.dtos.validadores;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = AlMenosUnCriterioValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AlMenosUnCriterio {
    String message() default "Debe especificar al menos un criterio de filtrado";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}