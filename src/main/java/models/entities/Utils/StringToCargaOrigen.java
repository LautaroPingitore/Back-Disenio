package models.entities.Utils;
import models.entities.CargaOrigen;

public interface StringToCargaOrigen {

    static CargaOrigen ParsearCargaOrigen (String cargaOrigen){
        if(cargaOrigen == null || cargaOrigen.isEmpty()) {
            return null;
        }

        switch (cargaOrigen) {
            case "MANUAL":
                return CargaOrigen.CARGA_MANUAL;
            case "DATASET":
                return CargaOrigen.CARGA_DATASET;
            case "CONTRIBUYENTE":
                return CargaOrigen.CARGA_CONTRIBUYENTE;
            default:
                return null; // o lanzar una excepción si es necesario
        }

    }
}
