package entities;

import lombok.Getter;

public class SolicitudEliminacion {
    private String titulo;
    @Getter
    private String justificacion;
    private EstadoSolicitud estado;

    public SolicitudEliminacion(String titulo, String justificacion) {
        this.titulo = titulo;
        this.justificacion = justificacion;
    }

    public void cambiarEstado(EstadoSolicitud nuevoEstado) {
        estado = nuevoEstado;
    }



    @Override
    public String toString() {
        return "Hecho: " + titulo + " \n Justificacion: " + justificacion + "\n";
    }
}
