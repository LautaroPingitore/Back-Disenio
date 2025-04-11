package entities;

import lombok.Getter;

public class SolicitudEliminacion {
    private String titulo;
    @Getter
    private String justificacion;
    private EstadoSolicitud estado;

    public void agregarSolicitud(Hecho hecho) {
        hecho.agregarSolicitudEliminacion(this);
    }

    // esto es un @Getter es lo mismo
//    public String justificacion() {
//        return justificacion;
//    }

    public SolicitudEliminacion(String titulo, String justificacion) {
        this.titulo = titulo;
        this.justificacion = justificacion;
    }

    @Override
    public String toString() {
        return "Hecho: " + titulo + " \n Justificacion: " + justificacion + "\n";
    }
}
