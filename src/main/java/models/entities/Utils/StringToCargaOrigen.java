package models.entities.Utils;

import models.entities.CargaOrigen;

public interface StringToCargaOrigen {
    static CargaOrigen toEnum(String cargaOrigen) {
        if (cargaOrigen == null || cargaOrigen.isEmpty()) {
            return null;
        }

        try {
            return CargaOrigen.valueOf(cargaOrigen.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Carga origen no válida: " + cargaOrigen);
        }
    }
}