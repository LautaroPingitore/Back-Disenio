package entities;

import lombok.Getter;

public class SolicitudEliminacion {
    private String titulo;
    @Getter
    private String justificacion;
    @Getter
    private EstadoSolicitud estado;

    public SolicitudEliminacion(String titulo, String justificacion) {
        this.titulo = titulo;
        this.justificacion = justificacion;
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    public void cambiarEstado(EstadoSolicitud estadoNuevo) {
        this.estado = estadoNuevo;
    }

    @Override
    public String toString() {
        return "Hecho: " + titulo + " \n Justificacion: " + justificacion + "\n";
    }


}
