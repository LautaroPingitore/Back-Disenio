package models.dtos.input;

import lombok.Data;

import java.util.Optional;

@Data
public class UsuarioInputDTO {
    private String nombre;
    private Optional<String> apellido;
    private Optional<String> email;
    private Optional<Integer> edad;

    public UsuarioInputDTO(String nombre, String apellido, String email, Integer edad) {
        this.nombre = nombre;
        this.apellido = Optional.ofNullable(apellido);
        this.email = Optional.ofNullable(email);
        this.edad = Optional.ofNullable(edad);
    }
}
