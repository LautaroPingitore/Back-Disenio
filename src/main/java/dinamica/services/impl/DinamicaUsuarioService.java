package dinamica.services.impl;

import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import utils.ParseFecha;
import dinamica.models.entities.Usuario;
import dinamica.models.repositories.IUsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaUsuarioService;


@Service
public class DinamicaUsuarioService implements IDinamicaUsuarioService {
    IUsuarioRepository usuarioRepository;

    public DinamicaUsuarioService(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Mono<UsuarioOutputDTO> signIn(SignUsuarioInputDTO signUsuarioInputDTO) {
        Usuario usuarioExistete = this.usuarioRepository.findByEmail(signUsuarioInputDTO.getEmail());
        if(usuarioExistete != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe un usuario con el nombre: " + signUsuarioInputDTO.getNombre()
            );
        }

        // TODO
        // if(!this.validador.validarContrasenia(usuarioInputDTO.getContrasenia())) {
        //  throw new ResponseStatusException(
        //          HttpStatus.BAD_REQUEST,
        //          "La contrasenia debe tener...."
        //   );
        // }

        var nuevoUsuario = new Usuario.Builder(
                signUsuarioInputDTO.getNombre(),
                signUsuarioInputDTO.getEmail(),
                signUsuarioInputDTO.getContrasenia()
        )
                .fechaNacimiento(ParseFecha.parseFecha(signUsuarioInputDTO.getFechaNacimiento()))
                .build();

        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);

        return Mono.just(UsuarioOutputDTO.toOutputDTO(nuevoUsuario));
    }
}
