package models.dtos.validadores;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;
import java.util.Collection;

public class AlMenosUnCampoNoNuloValidator implements ConstraintValidator<AlMenosUnAtributo, Object> {

    private String[] campos;

    @Override
    public void initialize(AlMenosUnAtributo constraintAnnotation) {
        this.campos = constraintAnnotation.campos();
    }

    @Override
    public boolean isValid(Object objeto, ConstraintValidatorContext context) {
        if (objeto == null) {
            return false;
        }

        // Si no se especificaron campos, validar todos
        if (campos == null || campos.length == 0) {
            return validarTodosCampos(objeto);
        }

        // Validar solo los campos especificados
        for (String campoNombre : campos) {
            try {
                Field campo = objeto.getClass().getDeclaredField(campoNombre);
                campo.setAccessible(true);
                Object valor = campo.get(objeto);

                if (esValido(valor)) {
                    return true;
                }
            } catch (Exception e) {
                // Campo no encontrado, ignorar
            }
        }

        return false;
    }

    private boolean validarTodosCampos(Object objeto) {
        for (Field campo : objeto.getClass().getDeclaredFields()) {
            try {
                campo.setAccessible(true);
                Object valor = campo.get(objeto);

                if (esValido(valor)) {
                    return true;
                }
            } catch (IllegalAccessException e) {
                // Ignorar campo inaccesible
            }
        }
        return false;
    }

    private boolean esValido(Object valor) {
        if (valor == null) {
            return false;
        }

        if (valor instanceof Collection) {
            return !((Collection<?>) valor).isEmpty();
        }

        if (valor instanceof String) {
            return !((String) valor).isEmpty();
        }

        return true;
    }
}
