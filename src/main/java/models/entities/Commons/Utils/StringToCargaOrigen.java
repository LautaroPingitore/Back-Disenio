package models.entities.Commons.Utils;
import models.entities.Commons.CargaOrigen;

public interface StringToCargaOrigen {

    static CargaOrigen ParsearCargaOrigen (String cargaOrigen){
        if(cargaOrigen == null || cargaOrigen.isEmpty()) {
            return null;
        }

        switch (cargaOrigen) {
            case "DINAMICA":
                return CargaOrigen.DINAMICA;
            case "ESTATICA":
                return CargaOrigen.ESTATICA;
            case "PROXY":
                return CargaOrigen.PROXY;
            default:
                return null; // o lanzar una excepción si es necesario
        }

    }
}
