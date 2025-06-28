package models.dtos.validadores.impl;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import models.dtos.validadores.AlMenosUnAtributo;

import java.lang.reflect.Field;
import java.util.*;

public class AlMenosUnCampoNoNuloValidator implements ConstraintValidator<AlMenosUnAtributo, Object> {

    private List<String> campos;
    private String mensajeError;

    @Override
    public void initialize(AlMenosUnAtributo constraintAnnotation) {
        this.campos = Arrays.asList(constraintAnnotation.campos());
        this.mensajeError = constraintAnnotation.message();
    }

    @Override
    public boolean isValid(Object objeto, ConstraintValidatorContext context) {
        if (objeto == null) {
            return false;
        }

        // Si no hay campos específicos definidos, validar TODOS los campos del objeto
        if (campos.isEmpty()) {
            campos = obtenerTodosLosCampos(objeto);
        }

        // Verificar cada campo
        for (String campoNombre : campos) {
            try {
                Field campo = objeto.getClass().getDeclaredField(campoNombre);
                campo.setAccessible(true);
                Object valor = campo.get(objeto);

                if (esValido(valor)) {
                    return true;
                }
            } catch (NoSuchFieldException e) {
                // Campo no existe, lo ignoramos
                continue;
            } catch (Exception e) {
                // Otros errores de reflexión
                throw new RuntimeException("Error al validar campo " + campoNombre, e);
            }
        }

        // Si llegamos aquí, ningún campo es válido
        personalizarMensajeError(context);
        return false;
    }

    private List<String> obtenerTodosLosCampos(Object objeto) {
        List<String> todosLosCampos = new ArrayList<>();
        for (Field campo : objeto.getClass().getDeclaredFields()) {
            todosLosCampos.add(campo.getName());
        }
        return todosLosCampos;
    }

    private boolean esValido(Object valor) {
        if (valor == null) {
            return false;
        }
        if (valor instanceof Collection) {
            return !((Collection<?>) valor).isEmpty();
        }
        if (valor instanceof String) {
            return !((String) valor).trim().isEmpty();
        }
        if (valor.getClass().isArray()) {
            return ((Object[]) valor).length > 0;
        }
        return true;
    }

    private void personalizarMensajeError(ConstraintValidatorContext context) {
        context.disableDefaultConstraintViolation();
        String mensaje = (mensajeError != null && !mensajeError.isEmpty())
                ? mensajeError
                : "Debe proporcionar al menos uno de los siguientes campos: " + String.join(", ", campos);

        context.buildConstraintViolationWithTemplate(mensaje)
                .addConstraintViolation();
    }
}