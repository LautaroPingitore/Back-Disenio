package models.dtos.output.dinamica;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.entities.Dinamica.Rol;
import models.entities.Dinamica.Usuario;

@Data
public class UsuarioOutputDTO {
    private Long id;
    private String nombre;
    private String email;
    private Integer edad;
    private Boolean admin;

    static public UsuarioOutputDTO toOutputDTO(Usuario usuario) {
        UsuarioOutputDTO usuarioOutputDTO = new UsuarioOutputDTO();
        usuarioOutputDTO.setId(usuario.getId());
        usuarioOutputDTO.setNombre(usuario.getNombre());
        usuarioOutputDTO.setEmail(usuario.getEmail());
        usuarioOutputDTO.setEdad(usuario.getEdad());
        if(usuario.getRol().equals(Rol.ADMINISTRADOR)) {
            usuarioOutputDTO.setAdmin(true);
        }

        return usuarioOutputDTO;
    }
}
