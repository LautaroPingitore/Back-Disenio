package dinamica.services.impl;

import dinamica.models.dto.input.LogUsuarioInputDTO;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import dinamica.models.entities.Rol;
import dinamica.models.entities.validators.IValidadorContrasenia;
import utils.JwtUtil;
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
    IValidadorContrasenia validador;

    public DinamicaUsuarioService(IUsuarioRepository usuarioRepository, IValidadorContrasenia validador) {
        this.usuarioRepository = usuarioRepository;
        this.validador = validador;
    }

    @Override
    public Mono<UsuarioOutputDTO> signIn(SignUsuarioInputDTO signUsuarioInputDTO) {
        Usuario usuarioExistete = this.usuarioRepository.findByEmail(signUsuarioInputDTO.getEmail());
        if(usuarioExistete != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un usuario con el email: " + signUsuarioInputDTO.getEmail()
            );
        }

        Usuario usuarioExistete2 = this.usuarioRepository.findByNombreUsuario((signUsuarioInputDTO.getNombreUsuario()));
        if(usuarioExistete2 != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un usuario con el nombre de usuario: " + signUsuarioInputDTO.getNombreUsuario()
            );
        }

         if(!this.validador.validarContrasenia(signUsuarioInputDTO.getContrasenia())) {
          throw new ResponseStatusException(
                  HttpStatus.BAD_REQUEST,
                  "La contrasenia debe tener...."
           );
         }

        var nuevoUsuario = new Usuario.Builder(
                signUsuarioInputDTO.getNombreUsuario(),
                signUsuarioInputDTO.getEmail(),
                signUsuarioInputDTO.getContrasenia()
        )
                .fechaNacimiento(ParseFecha.parseFecha(signUsuarioInputDTO.getFechaNacimiento()))
                .build();

        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);
        String accessToken = this.generarAccessToken(nuevoUsuario.getNombreUsuario());
        String refreshToken = this.generarRefreshToken(nuevoUsuario.getNombreUsuario());

        return Mono.just(UsuarioOutputDTO.from(nuevoUsuario, accessToken, refreshToken));
    }

    @Override
    public Mono<UsuarioOutputDTO> logIn(LogUsuarioInputDTO input) {
        Usuario usuarioExistete = this.usuarioRepository.findByNombreUsuario(input.getNombreUsuario());
        if(usuarioExistete == null || !usuarioExistete.getContrasenia().equals(input.getContrasenia())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Usuario o contrasenia incorrectos"
            );
        }
        String accessToken = this.generarAccessToken(input.getNombreUsuario());
        String refreshToken = this.generarRefreshToken(input.getNombreUsuario());

        return Mono.just(UsuarioOutputDTO.from(usuarioExistete, accessToken, refreshToken));
    }

    @Override
    public Mono<Boolean> darAdmin(Long idAdmin, Long idUsuario) {
        Usuario admin = this.usuarioRepository.findById(idAdmin).orElse(null);
        if(admin == null || !admin.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Solo un admin puede dar rol de admin"
            );
        }

        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null || usuario.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No existe el usuario con id: " + idUsuario
            );
        }

        usuario.setRol(Rol.ADMINISTRADOR);
        this.usuarioRepository.save(usuario);

        return Mono.just(true);
    }

    @Override
    public String generarAccessToken(String nombreUsuario) {
        return JwtUtil.generarAccessToken(nombreUsuario);
    }

    @Override
    public String generarRefreshToken(String nombreUsuario) {
        return JwtUtil.generarRefreshToken(nombreUsuario);
    }
}
