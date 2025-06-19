package services.dinamica.impl;

import models.dtos.input.dinamica.UsuarioInputDTO;
import models.dtos.output.dinamica.UsuarioOutputDTO;
import models.entities.Dinamica.Usuario;
import models.repositories.dinamica.IUsuarioRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaUsuarioService;

@Profile("Dinamica")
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
            return Mono.error(new IllegalArgumentException("Usuario ya existe"));
        }

        var nuevoUsuario = new Usuario.Builder(usuarioInputDTO.getNombre())
                .email(usuarioInputDTO.getEmail())
                .edad(usuarioInputDTO.getEdad())
                .admin(usuarioInputDTO.getAdmin())
                .build();

        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);

        return Mono.just(UsuarioOutputDTO.toOutputDTO(nuevoUsuario));
    }
}
