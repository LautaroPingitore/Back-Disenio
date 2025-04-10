package entities;

import lombok.Getter;
import java.util.List;

@Getter
public class Usuario {
    private boolean esContribuyente = false;
    private String nombre;
    private String apellido;
    private String email;
    private Integer edad;
    // ....

    public Usuario() {
        this.nombre = "";
        this.apellido = "";
        this.email = "";
        this.edad = 0;
    }

    public void verTodosHechos(Coleccion coleccion) {
        List<Hecho> hechos = coleccion.getHechos();
        for (Hecho h : hechos) {
            System.out.println(h);
        }
    }

    public List<Hecho> verHechosFiltrados(String filtro) {
        //TODO: Funcion verHechosFiltrados
        return null;
    }

    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        SolicitudEliminacion solicitud = new SolicitudEliminacion(hecho.getTitulo(), justificacion);
        solicitud.agregarSolicitud(hecho);
    }

    public void subirHecho(Hecho hecho) {
        //TODO: subirHecho
        esContribuyente = true;
    }

}
