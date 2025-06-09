package models.entities.Agregacion;

import lombok.Data;
import models.entities.Hecho;

@Data
public class SolicitudEliminacion {
    private Long id;

    private HechoAgregacion hecho;
    private String justificacion;
    private EstadoSolicitud estado;

    private SolicitudEliminacion(Builder builder) {
        this.hecho = builder.hecho;
        this.justificacion = builder.justificacion;
        this.estado = EstadoSolicitud.PENDIENTE;

    }

    public void manejarSolicitud(Boolean seElimina) {
        if (seElimina) {
            this.setEstado(EstadoSolicitud.APROBADA);
            hecho.eliminarHecho();
        } else {
            this.setEstado(EstadoSolicitud.RECHAZADA);
        }
    }

    public static class Builder {

        private final String justificacion;
        private final HechoAgregacion hecho;

        public Builder(String justificacion, HechoAgregacion hecho) {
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
