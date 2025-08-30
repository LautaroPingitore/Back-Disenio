package _exceptions.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import _exceptions.validators.impl.AlMenosUnCampoNoNuloValidator;

import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AlMenosUnCampoNoNuloValidator.class)
public @interface AlMenosUnAtributo {
    String message() default "";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String[] campos() default {};
}