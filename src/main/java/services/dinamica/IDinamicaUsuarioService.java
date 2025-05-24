package services.dinamica;

import models.dtos.input.UsuarioInputDTO;
import models.dtos.output.UsuarioOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaUsuarioService {
    public Mono<UsuarioOutputDTO> login(UsuarioInputDTO usuarioInputDTO);
}
