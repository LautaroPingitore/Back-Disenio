package dinamica.models.dto.output;

import lombok.Data;
import dinamica.models.entities.Rol;
import dinamica.models.entities.Usuario;

import java.sql.Date;

@Data
public class UsuarioOutputDTO {
    private Long id;
    private String nombreUsuario;
    private String email;
    private Date fechaNacimiento;
    private Rol rol;
    private String token;
    private String refreshToken;

    static public UsuarioOutputDTO from(Usuario usuario) {
        UsuarioOutputDTO usuarioOutputDTO = new UsuarioOutputDTO();
        usuarioOutputDTO.setId(usuario.getId());
        usuarioOutputDTO.setNombreUsuario(usuario.getNombreUsuario());
        usuarioOutputDTO.setEmail(usuario.getEmail());
        usuarioOutputDTO.setFechaNacimiento(usuario.getFechaNacimiento());
        usuarioOutputDTO.setRol(usuario.getRol());
        return usuarioOutputDTO;
    }

}
