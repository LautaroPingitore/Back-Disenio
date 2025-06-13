package services.dinamica.impl;

import models.dtos.input.dinamica.UsuarioInputDTO;
import models.dtos.output.proxy.UsuarioOutputDTO;
import models.entities.Dinamica.Usuario;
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
                usuarioInputDTO.getApellido(),
                usuarioInputDTO.getEmail(),
                usuarioInputDTO.getEdad()
        );
        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);

        return Mono.just(UsuarioOutputDTO.toOutputDTO(nuevoUsuario));
    }
}
