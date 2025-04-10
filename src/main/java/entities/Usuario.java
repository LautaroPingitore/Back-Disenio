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

    public void verTodosHechos(Coleccion coleccion) {
        List<Hecho> hechos = coleccion.hechos();
        for (Hecho h : hechos) {
            System.out.println(h);
        }
    }

    public List<Hecho> verHechosFiltrados(String filtro) {
        return null;
    }

    public void solicitarEliminacion(String titulo, String justificacion) {
        SolicitudEliminacion solicitud = new SolicitudEliminacion(titulo, justificacion);
        solicitud.agregarSolicitud();
    }

    public void subirHecho(Hecho hecho) {
        esContribuyente = true;
    }

}
