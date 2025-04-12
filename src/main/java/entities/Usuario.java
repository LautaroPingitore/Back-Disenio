package entities;

import lombok.Getter;
import lombok.Setter;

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

    // como dice que el campo obligatorio es el nombre es el unico que se pone en el constructor, el resto se puede setear

    // TODO consultar si esta bien tener este constructor para los anonimos
    public Usuario(){

    }
    public Usuario(String nombre) {
        this.nombre = nombre;
    }


    // el usuario no va a tener un metodo ver hechos, cuando los quiera ver en la vista de la pagina se manda una
    // solicitud al controller y el controller toma desde la base de datos todos los hechos instanciados y se los muestra
    // pero este metodo no haria nada
    public void verTodosHechos(Coleccion coleccion) {
        List<Hecho> hechos = coleccion.getHechos();
        for (Hecho h : hechos) {
            System.out.println(h);
        }
    }

//    public List<Hecho> verHechosFiltrados(String filtro) {
//        //TODO: Funcion verHechosFiltrados
//        return null;
//    }

    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        SolicitudEliminacion solicitud = new SolicitudEliminacion(hecho.getTitulo(), justificacion);
        solicitud.agregarSolicitud(hecho);
    }

//    public void subirHecho(Hecho hecho) {
//        //TODO: subirHecho
//        esContribuyente = true;
//    }

}
