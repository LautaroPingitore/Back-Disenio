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

    public Usuario(){}
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.rol = Rol.CONTRIBUYENTE;
    }
}
