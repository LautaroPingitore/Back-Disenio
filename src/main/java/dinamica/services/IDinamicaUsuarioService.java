package dinamica.services;

import dinamica.models.dto.input.LogUsuarioInputDTO;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IDinamicaUsuarioService {
    UsuarioOutputDTO signIn(SignUsuarioInputDTO signUsuarioInputDTO);
    UsuarioOutputDTO logIn(LogUsuarioInputDTO logUsuarioInputDTO);
    UsuarioOutputDTO refreshToken(String refreshToken);
    void darAdmin(Long idAdmin, Long idUsuario);

    // Para tests
    String crearVariosUsuarios(List<SignUsuarioInputDTO> usuariosMono);
    Boolean existeUsuario(String nombreUsuario);
    void hacerAdmin(Long idUsuario);
}
