package models.dtos.validadores.impl;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import models.dtos.validadores.ValidEnumNombre;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EnumNombreValidator implements ConstraintValidator<ValidEnumNombre, String> {

    private Set<String> valoresNormalizados;

    @Override
    public void initialize(ValidEnumNombre constraintAnnotation) {
        valoresNormalizados = Stream.of(constraintAnnotation.valores())
                .map(this::normalizar)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true; // o false si querés que null sea inválido
        return valoresNormalizados.contains(normalizar(value));
    }

    private String normalizar(String input) {
        return input == null ? null :
                input.replaceAll("\\s+", "") // eliminar todos los espacios
                        .toUpperCase();        // ignorar mayúsculas/minúsculas
    }
}