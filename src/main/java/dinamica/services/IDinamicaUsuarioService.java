package dinamica.services;

import dinamica.models.dto.input.LogUsuarioInputDTO;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaUsuarioService {
    public Mono<UsuarioOutputDTO> signIn(SignUsuarioInputDTO signUsuarioInputDTO);
    public Mono<UsuarioOutputDTO> logIn(LogUsuarioInputDTO logUsuarioInputDTO);
    public Mono<Boolean> darAdmin(Long idAdmin, Long idUsuario);
    String generarAccessToken(String nombreUsuario);
    String generarRefreshToken(String nombreUsuario);
}
