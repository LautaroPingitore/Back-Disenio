package models.dtos.validadores;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import models.dtos.input.agregacion.CriterioPertenenciaInputDTO;

public class AlMenosUnCriterioValidator implements ConstraintValidator<AlMenosUnCriterio, CriterioPertenenciaInputDTO> {
    @Override
    public boolean isValid(CriterioPertenenciaInputDTO value, ConstraintValidatorContext context) {
        if (value == null) return false;

        boolean tieneCategorias = value.getIdCategorias() != null && !value.getIdCategorias().isEmpty();
        boolean tienePaises = value.getIdPaises() != null && !value.getIdPaises().isEmpty();
        boolean tieneFechas = value.getFechas() != null &&
                (value.getFechas().getFechaInicio() != null || value.getFechas().getFechaFin() != null);

        return tieneCategorias || tienePaises || tieneFechas;
    }
}
