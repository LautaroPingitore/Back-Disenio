package _exceptions.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import _exceptions.validators.impl.EnumNombreValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EnumNombreValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEnumNombre {
    String message() default "Uno o más valores no están permitidos";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String[] valores();
}