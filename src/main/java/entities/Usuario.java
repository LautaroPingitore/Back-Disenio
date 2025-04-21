package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Usuario {
    // private boolean esContribuyente = false;
    private String nombre;
    private String apellido;
    private String email;
    private Integer edad;
    private Rol rol;
    private List<SolicitudEliminacion> solicitudes = new ArrayList<>();

    public Usuario(){}
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.rol = Rol.CONTRIBUYENTE;
    }


    // estas funciones serian parte de una capa de controller
    // el usuario no va a tener un metodo ver hechos, cuando los quiera ver en la vista de la pagina se manda una
    // solicitud al controller y el controller toma desde la base de datos todos los hechos instanciados y se los muestra
    // pero este metodo no haria nada
//    public void verTodosHechos(Coleccion coleccion) {
//        List<Hecho> hechos = coleccion.getHechos();
//        for (Hecho h : hechos) {
//            System.out.println(h);
//        }
//    }

    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        if(rol == Rol.CONTRIBUYENTE) {
            SolicitudEliminacion solicitud = new SolicitudEliminacion(hecho.getTitulo().getNombre(), justificacion);
            hecho.agregarSolicitudEliminacion(solicitud);
            this.solicitudes.add(solicitud);
        }

    }

//    public void subirHecho(Hecho hecho) {
//        esContribuyente = true;
//    }

}
