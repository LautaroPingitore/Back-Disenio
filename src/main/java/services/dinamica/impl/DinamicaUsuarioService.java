package services.dinamica.impl;

import models.dtos.input.UsuarioInputDTO;
import models.dtos.output.UsuarioOutputDTO;
import models.entities.Usuario;
import models.repositories.IUsuarioRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaUsuarioService;

@Service
public class DinamicaUsuarioService implements IDinamicaUsuarioService {
    IUsuarioRepository usuarioRepository;

    public DinamicaUsuarioService(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Mono<UsuarioOutputDTO> login(UsuarioInputDTO usuarioInputDTO) {
        Usuario usuarioExistete = this.usuarioRepository.getByName(usuarioInputDTO.getNombre());
        if(usuarioExistete != null) {
            return null;
        }

        var nuevoUsuario = new Usuario(usuarioInputDTO.getNombre(),
                usuarioInputDTO.getApellido().orElse(null),
                usuarioInputDTO.getEmail().orElse(null),
                usuarioInputDTO.getEdad().orElse(null)
        );
        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);

        return Mono.just(UsuarioOutputDTO.toOutputDTO(nuevoUsuario));
    }
}
