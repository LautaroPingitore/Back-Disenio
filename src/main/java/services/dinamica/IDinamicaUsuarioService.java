package services.dinamica;

import models.dtos.input.dinamica.UsuarioInputDTO;
import models.dtos.output.dinamica.UsuarioOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaUsuarioService {
    public Mono<UsuarioOutputDTO> signIn(UsuarioInputDTO usuarioInputDTO);
}
