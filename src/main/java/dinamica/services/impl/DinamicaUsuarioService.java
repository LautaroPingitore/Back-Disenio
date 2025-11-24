package dinamica.services.impl;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import _exceptions.UnauthorizedException;
import dinamica.models.dto.input.LogUsuarioInputDTO;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import dinamica.models.entities.Rol;
import dinamica.models.entities.validators.IValidadorContrasenia;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import utils.JwtUtil;
import utils.ParseFecha;
import dinamica.models.entities.Usuario;
import dinamica.models.repositories.IUsuarioRepository;
import org.springframework.stereotype.Service;
import dinamica.services.IDinamicaUsuarioService;

import java.util.List;


@Service
public class DinamicaUsuarioService implements IDinamicaUsuarioService {
    private IUsuarioRepository usuarioRepository;
    private IValidadorContrasenia validador;
    private PasswordEncoder encoder;

    public DinamicaUsuarioService(IUsuarioRepository usuarioRepository, IValidadorContrasenia validador, PasswordEncoder encoder) {
        this.usuarioRepository = usuarioRepository;
        this.validador = validador;
        this.encoder = encoder;
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public UsuarioOutputDTO signIn(SignUsuarioInputDTO signUsuarioInputDTO) {
        Usuario usuarioExistete = this.usuarioRepository.findByEmail(signUsuarioInputDTO.getEmail());
        if(usuarioExistete != null) {
            throw new ConflictException("Usuario con email: " + signUsuarioInputDTO.getEmail() + " ya existe");
        }

        Usuario usuarioExistete2 = this.usuarioRepository.findByNombreUsuario((signUsuarioInputDTO.getNombreUsuario()));
        if(usuarioExistete2 != null) {
            throw new ConflictException("Usuario con nombre de usuario: " + signUsuarioInputDTO.getNombreUsuario() + " ya existe");
        }

        if(!this.validador.validarContrasenia(signUsuarioInputDTO.getContrasenia())) {
            throw new BadRequestException(this.validador.requisitosContrasenia());
        }

        String contraseniaCodificada = this.encoder.encode(signUsuarioInputDTO.getContrasenia());

        var nuevoUsuario = new Usuario.Builder(
                signUsuarioInputDTO.getNombreUsuario(),
                signUsuarioInputDTO.getEmail(),
                contraseniaCodificada
        )
                .fechaNacimiento(ParseFecha.parseFecha(signUsuarioInputDTO.getFechaNacimiento()))
                .build();

        nuevoUsuario = this.usuarioRepository.save(nuevoUsuario);
        String accessToken = this.generarAccessToken(nuevoUsuario.getNombreUsuario());
        String refreshToken = this.generarRefreshToken(nuevoUsuario.getNombreUsuario());

        var output = UsuarioOutputDTO.from(nuevoUsuario);
        output.setToken(accessToken);
        output.setRefreshToken(refreshToken);
        return output;
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public UsuarioOutputDTO logIn(LogUsuarioInputDTO input) {
        Usuario usuarioExistete = this.usuarioRepository.findByNombreUsuario(input.getNombreUsuario());
        if(usuarioExistete == null) {
            throw new UnauthorizedException("Credenciales invalidas");
        }

        if(!this.encoder.matches(input.getContrasenia(), usuarioExistete.getContrasenia())) {
            throw new UnauthorizedException("Credenciales invalidas");
        }

        String accessToken = this.generarAccessToken(input.getNombreUsuario());
        String refreshToken = this.generarRefreshToken(input.getNombreUsuario());

        var output = UsuarioOutputDTO.from(usuarioExistete);
        output.setToken(accessToken);
        output.setRefreshToken(refreshToken);
        return output;
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public void darAdmin(Long idAdmin, Long idUsuario) {
        Usuario admin = this.usuarioRepository.findById(idAdmin).orElse(null);
        if(admin == null || !admin.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new UnauthorizedException("No tienes permisos para realizar esta accion");
        }

        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null || usuario.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new NotFoundException("No se encontro el usuario o ya es administrador");
        }

        usuario.setRol(Rol.ADMINISTRADOR);
        this.usuarioRepository.save(usuario);
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public UsuarioOutputDTO refreshToken(String refreshToken) {
        String nombreUsuario = JwtUtil.validarToken(refreshToken);
        Usuario usuarioExistete = this.usuarioRepository.findByNombreUsuario(nombreUsuario);
        if(usuarioExistete == null) {
            throw new UnauthorizedException("Token invalido");
        }
        String newAccessToken = this.generarAccessToken(nombreUsuario);
        String newRefreshToken = this.generarRefreshToken(nombreUsuario);

        var output = UsuarioOutputDTO.from(usuarioExistete);
        output.setToken(newAccessToken);
        output.setRefreshToken(newRefreshToken);
        return output;
    }

    public String generarAccessToken(String nombreUsuario) {
        return JwtUtil.generarAccessToken(nombreUsuario);
    }

    public String generarRefreshToken(String nombreUsuario) {
        return JwtUtil.generarRefreshToken(nombreUsuario);
    }

    // Para tests
    @Override
    @Transactional("dinamicaTransactionManager")
    public String crearVariosUsuarios(List<SignUsuarioInputDTO> usuarios) {
        usuarios.forEach(this::signIn);
        return "Usuarios creados correctamente";
    }

    @Override
    public Boolean existeUsuario(String nombreUsuario) {
        Usuario usuarioExistete = this.usuarioRepository.findByNombreUsuario(nombreUsuario);
        return usuarioExistete != null;
    }

    @Override
    public void hacerAdmin(Long idUsuario) {
        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null || usuario.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new NotFoundException("No se encontro el usuario o ya es administrador");
        }
        usuario.setRol(Rol.ADMINISTRADOR);
        this.usuarioRepository.save(usuario);
    }
}
