package dinamica.services;

import dinamica.models.dto.input.LogUsuarioInputDTO;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaUsuarioService {
    UsuarioOutputDTO signIn(SignUsuarioInputDTO signUsuarioInputDTO);
    UsuarioOutputDTO logIn(LogUsuarioInputDTO logUsuarioInputDTO);
    void darAdmin(Long idAdmin, Long idUsuario);
}
