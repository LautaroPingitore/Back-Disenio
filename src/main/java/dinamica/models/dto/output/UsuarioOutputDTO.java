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
    private Boolean admin;
    private String token;
    private String refreshToken;

    static public UsuarioOutputDTO from(Usuario usuario, String token, String refreshToken) {
        UsuarioOutputDTO usuarioOutputDTO = new UsuarioOutputDTO();
        usuarioOutputDTO.setId(usuario.getId());
        usuarioOutputDTO.setNombreUsuario(usuario.getNombreUsuario());
        usuarioOutputDTO.setEmail(usuario.getEmail());
        usuarioOutputDTO.setFechaNacimiento(usuario.getFechaNacimiento());
        if(usuario.getRol().equals(Rol.ADMINISTRADOR)) {
            usuarioOutputDTO.setAdmin(true);
        }
        usuarioOutputDTO.setToken(token);
        usuarioOutputDTO.setRefreshToken(refreshToken);
        return usuarioOutputDTO;
    }

}
