package models.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Usuario {

    private String nombre;
    private String apellido;
    private String email;
    private Integer edad;
    private Rol rol;
    private Long id;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.rol = Rol.CONTRIBUYENTE;
    }
}
