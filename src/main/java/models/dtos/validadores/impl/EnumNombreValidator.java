package models.dtos.validadores.impl;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import models.dtos.validadores.ValidEnumNombre;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EnumNombreValidator implements ConstraintValidator<ValidEnumNombre, List<String>> {

    private Set<String> valoresNormalizados;

    @Override
    public void initialize(ValidEnumNombre constraintAnnotation) {
        valoresNormalizados = Stream.of(constraintAnnotation.valores())
                .map(this::normalizar)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(List<String> values, ConstraintValidatorContext context) {
        if (values == null || values.isEmpty()) return true;

        return values.stream()
                .allMatch(value -> valoresNormalizados.contains(normalizar(value)));
    }

    private String normalizar(String input) {
        return input == null ? null :
                input.replaceAll("\\s+", "")
                        .toUpperCase();
    }
}