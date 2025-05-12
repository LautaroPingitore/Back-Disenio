package models.entities;
import lombok.*;
import lombok.Getter;
import lombok.Setter;

@Getter
public class SolicitudEliminacion {
    @Setter
    private Long id;

    private Hecho hecho;
    private String justificacion;
    private EstadoSolicitud estado;

    private SolicitudEliminacion(Builder builder) {
        this.hecho = builder.hecho;
        this.justificacion = builder.justificacion;
        this.estado = builder.estado;

    }

    static public void crearSolicitud(Hecho hecho, String justificacion) {
        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(justificacion, hecho).build();
        hecho.agregarSolicitudEliminacion(solicitud);
    }

    public void manejarSolicitud(Boolean seElimina) {
        if (seElimina) {
            this.cambiarEstado(EstadoSolicitud.APROBADA);
            hecho.eliminarHecho();
        } else {
            this.cambiarEstado(EstadoSolicitud.APROBADA);
            hecho.eliminarSolicitudEliminacion(this);
        }
    }

    private void cambiarEstado(EstadoSolicitud estadoNuevo) {
        this.estado = estadoNuevo;
    }
    public static class Builder {

        private final String justificacion;
        private final Hecho hecho;
        private EstadoSolicitud estado;

        public Builder(String justificacion, Hecho hecho) {
            this.justificacion = justificacion;
            this.hecho = hecho;
            this.estado = EstadoSolicitud.PENDIENTE;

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
