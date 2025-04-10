package entities;

public class SolicitudEliminacion {
    private String titulo;
    private String justificacion;
    private EstadoSolicitud estado;

    public void agregarSolicitud() {
        // agrega la solicitud a la lista del hehco
    }
    public String justificacion() {
        return justificacion;
    }

    public SolicitudEliminacion(String titulo, String justificacion) {
        this.titulo = titulo;
        this.justificacion = justificacion;
    }


    @Override
    public String toString() {
        return "Hecho: " + titulo + " \n Justificacion: " + justificacion + "\n";
    }
}
