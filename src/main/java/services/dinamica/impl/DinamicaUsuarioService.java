package services.dinamica.impl;

import models.dtos.input.dinamica.UsuarioInputDTO;
import models.dtos.output.dinamica.UsuarioOutputDTO;
import models.entities.Dinamica.Usuario;
import models.repositories.dinamica.IUsuarioRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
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
    public Mono<UsuarioOutputDTO> signIn(UsuarioInputDTO usuarioInputDTO) {
        Usuario usuarioExistete = this.usuarioRepository.getByName(usuarioInputDTO.getNombre());
        if(usuarioExistete != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe un usuario con el nombre: " + usuarioInputDTO.getNombre()
            );
        }

        // TODO
        // if(!this.validador.validarContrasenia(usuarioInputDTO.getContrasenia())) {
        //  throw new ResponseStatusException(
        //          HttpStatus.BAD_REQUEST,
        //          "La contrasenia debe tener...."
        //   );
        // }

        var nuevoUsuario = new Usuario.Builder(usuarioInputDTO.getNombre(), usuarioInputDTO.getEmail(), usuarioInputDTO.getContrasenia())
                .edad(usuarioInputDTO.getEdad())
                .admin(usuarioInputDTO.getAdmin())
                .build();

        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);

        return Mono.just(UsuarioOutputDTO.toOutputDTO(nuevoUsuario));
    }
}
