package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Usuario {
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

    public void solicitarEliminacion(Hecho hecho, String justificacion) throws IllegalAccessException {
        if(rol == Rol.CONTRIBUYENTE) {
            SolicitudEliminacion solicitud = new SolicitudEliminacion(hecho.getTitulo().getNombre(), justificacion);
            hecho.agregarSolicitudEliminacion(solicitud);
            this.solicitudes.add(solicitud);
        }   else {
            throw new IllegalAccessException("No se puede solicitar eliminacion ya que no es contribuyente");
        }

    }

}
