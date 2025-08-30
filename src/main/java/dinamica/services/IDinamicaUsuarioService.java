package dinamica.services;

import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaUsuarioService {
    public Mono<UsuarioOutputDTO> signIn(SignUsuarioInputDTO signUsuarioInputDTO);
}
