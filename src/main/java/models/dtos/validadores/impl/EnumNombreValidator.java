package models.dtos.validadores.impl;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import models.dtos.validadores.ValidEnumNombre;

public class EnumNombreValidator implements ConstraintValidator<ValidEnumNombre, String> {

    private Class<? extends Enum<?>> enumClass;

    @Override
    public void initialize(ValidEnumNombre constraintAnnotation) {
        this.enumClass = constraintAnnotation.enumClass();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true; // podés cambiar esto si querés que null sea inválido

        String valorMayuscula = value.toUpperCase();

        for (Enum<?> enumValue : enumClass.getEnumConstants()) {
            if (enumValue.name().equals(valorMayuscula)) {
                return true;
            }
        }
        return false;
    }
}
