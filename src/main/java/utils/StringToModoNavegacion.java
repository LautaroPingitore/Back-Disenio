package utils;

import agregacion.models.entities.Consenso.ModoNavegacion;

public interface StringToModoNavegacion {
    static ModoNavegacion ParsearModoNavegacion(String modoNavegacion) {
        if (modoNavegacion == null || modoNavegacion.isEmpty()) {
            return null;
        }

        modoNavegacion = modoNavegacion.toUpperCase().replace(" ", "");

        switch (modoNavegacion) {
            case "CURADA":
                return ModoNavegacion.CURADA;
            case "IRRESTRICTA":
                return ModoNavegacion.IRRESTRICTA;
            default:
                return null; // o lanzar una excepción si es necesario
        }
    }
}
