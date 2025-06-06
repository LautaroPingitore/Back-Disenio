package models.entities.Agregacion;

import lombok.Data;
import models.entities.Hecho;

@Data
public class SolicitudEliminacion {
    private Long id;

    private Hecho hecho;
    private String justificacion;
    private EstadoSolicitud estado;

    private SolicitudEliminacion(Builder builder) {
        this.hecho = builder.hecho;
        this.justificacion = builder.justificacion;
        this.estado = EstadoSolicitud.PENDIENTE;

    }

    static public void crearSolicitud(Hecho hecho, String justificacion) {
        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(justificacion, hecho).build();
        hecho.agregarSolicitudEliminacion(solicitud);
    }

    public void manejarSolicitud(Boolean seElimina) {
        if (seElimina) {
            this.setEstado(EstadoSolicitud.APROBADA);
            hecho.eliminarHecho();
        } else {
            this.setEstado(EstadoSolicitud.APROBADA);
            hecho.eliminarSolicitudEliminacion(this);
        }
    }

    public static class Builder {

        private final String justificacion;
        private final Hecho hecho;

        public Builder(String justificacion, Hecho hecho) {
            this.justificacion = justificacion;
            this.hecho = hecho;
        }

        public SolicitudEliminacion build() {
            return new SolicitudEliminacion(this);
        }


    }

    @Override
    public String toString() {
        return "Hecho: " + this.hecho.getTitulo() + " \n Justificacion: " + justificacion + "\n";
    }
}
