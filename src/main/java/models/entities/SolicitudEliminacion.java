package models.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
public class SolicitudEliminacion {
    @Setter
    private Long id;

    private Hecho hecho;
    private String justificacion;
    private EstadoSolicitud estado;

    private SolicitudEliminacion(Hecho hecho, String justificacion) {
        this.hecho = hecho;
        this.justificacion = justificacion;
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    static public void crearSolicitud(Hecho hecho, String justificacion) {
        SolicitudEliminacion solicitud = new SolicitudEliminacion(hecho, justificacion);
        hecho.agregarSolicitudEliminacion(solicitud);
    }

    public void manejarSolicitud(Boolean seElimina) {
        if(seElimina) {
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

    @Override
    public String toString() {
        return "Hecho: " + this.hecho.getTitulo() + " \n Justificacion: " + justificacion + "\n";
    }



}
