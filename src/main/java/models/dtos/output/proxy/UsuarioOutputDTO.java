package models.dtos.output.proxy;

import lombok.Data;
import models.entities.Dinamica.Usuario;

import java.util.Optional;

@Data
public class UsuarioOutputDTO {
    private Long id;
    private String nombre;
    private Optional<String> apellido;
    private Optional<String> email;
    private Optional<Integer> edad;

    static public UsuarioOutputDTO toOutputDTO(Usuario usuario) {
        UsuarioOutputDTO usuarioOutputDTO = new UsuarioOutputDTO();
        usuarioOutputDTO.setId(usuario.getId());
        usuarioOutputDTO.setNombre(usuario.getNombre());
        usuarioOutputDTO.setApellido(usuario.getApellido());
        usuarioOutputDTO.setEmail(usuario.getEmail());
        usuarioOutputDTO.setEdad(usuario.getEdad());

        return usuarioOutputDTO;
    }
}
