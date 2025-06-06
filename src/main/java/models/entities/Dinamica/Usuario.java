package models.entities.Dinamica;

import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

@Getter
@Setter
public class Usuario {

    private Long id;
    private String nombre;
    private Optional<String> apellido;
    private Optional<String> email;
    private Optional<Integer> edad;
    private Rol rol;

    public Usuario(String nombre, String apellido, String email, Integer edad) {
        this.nombre = nombre;
        this.apellido = Optional.ofNullable(apellido);
        this.email = Optional.ofNullable(email);
        this.edad = Optional.ofNullable(edad);
        this.rol = Rol.CONTRIBUYENTE;
    }
}
