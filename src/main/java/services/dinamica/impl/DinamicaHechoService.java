package services.dinamica.impl;

import models.dtos.input.HechoInputDTO;
import models.dtos.input.dinamica.DinamicaHechoInputDTO;
import models.dtos.input.dinamica.SolicitudCambioInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.dinamica.DinamicaHechoOutputDTO;
import models.dtos.output.dinamica.SolicitudCambioOutputDTO;
import models.entities.*;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.*;
import models.entities.Dinamica.HechoDinamica;
import models.entities.Dinamica.Rol;
import models.entities.Dinamica.SolicitudCambio;
import models.entities.Dinamica.Usuario;
import models.entities.Commons.Utils.ParseFecha;
import models.repositories.*;
import models.repositories.agregacion.IAgregacionHechoRepository;
import models.repositories.dinamica.IDinamicaHechoRepository;
import models.repositories.dinamica.ISolicitudCambioRepository;
import models.repositories.dinamica.IUsuarioRepository;
import models.repositories.general.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaHechoService;

import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.Date;

@Service
public class DinamicaHechoService implements IDinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IAgregacionHechoRepository agregacionHechosRepository;
    private IDinamicaHechoRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private ICiudadRepository ciudadRepository;
    private IPaisRepository paisRepository;
    private IUsuarioRepository usuarioRepository;
    private ISolicitudCambioRepository solicitudCambioRepository;
    private ITipoHechoRepository tipoHechoRepository;
    private IEtiquetaRepository etiquetaRepository;

    public DinamicaHechoService(IAgregacionHechoRepository agregacionHechosRepository,
                                IDinamicaHechoRepository hechosRepository,
                                ICategoriaRepository coleccionRepository,
                                ICiudadRepository ciudadRepository,
                                IPaisRepository paisRepository,
                                IUsuarioRepository usuarioRepository,
                                ISolicitudCambioRepository solicitudCambioRepository,
                                ITipoHechoRepository tipoHechoRepository,
                                IEtiquetaRepository etiquetaRepository) {

        this.agregacionHechosRepository = agregacionHechosRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = coleccionRepository;
        this.ciudadRepository = ciudadRepository;
        this.paisRepository = paisRepository;
        this.usuarioRepository = usuarioRepository;
        this.solicitudCambioRepository = solicitudCambioRepository;
        this.tipoHechoRepository = tipoHechoRepository;
        this.etiquetaRepository = etiquetaRepository;
    }

    @Override
    public Mono<DinamicaHechoOutputDTO> create(DinamicaHechoInputDTO hechoInputDTO, Long idUsuario) {

        var categoria = this.categoriaRepository.getByName(hechoInputDTO.getCategoria().toLowerCase());
        if (categoria == null) {
            categoria = this.categoriaRepository.save(new Categoria(hechoInputDTO.getCategoria()));
        }

        var ciudad = this.ciudadRepository.getByNombre(hechoInputDTO.getCiudad().getNombre());
        if(ciudad == null) {
            var pais = this.paisRepository.getByName(hechoInputDTO.getCiudad().getPaisOrigen());
            if(pais == null) {
                pais = this.paisRepository.save(new Pais(hechoInputDTO.getCiudad().getPaisOrigen()));
            }
            ciudad = this.ciudadRepository.save(new Ciudad(hechoInputDTO.getCiudad().getPaisOrigen(), pais));

        }

        var tipoHecho = this.tipoHechoRepository.getByTipo(hechoInputDTO.getTipoHecho());
        if(tipoHecho == null) {
            tipoHecho = this.tipoHechoRepository.save(new TipoHecho(hechoInputDTO.getTipoHecho()));
        }

        HechoDinamica hecho = new HechoDinamica.Builder(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoria,
                ciudad,
                Date.from(Instant.from(LocalDate.now())),
                ParseFecha.parseFecha(hechoInputDTO.getFecha()),
                tipoHecho
        ).build();

        if(hechoInputDTO.getEtiquetas() != null) {
            hechoInputDTO.getEtiquetas().forEach(e -> {
                var etiqueta = this.etiquetaRepository.getByName(e);
                if(etiqueta == null) {
                    etiqueta = this.etiquetaRepository.save(new Etiqueta(e));
                }
                if(!hecho.getEtiquetas().contains(etiqueta)) {
                    hecho.getEtiquetas().add(etiqueta);
                }
            });
        }

        if(idUsuario != null) {
            Usuario usuario = this.usuarioRepository.getById(idUsuario);
            if(usuario == null) throw new IllegalArgumentException("Usuario no encontrado");
            if(usuario.getRol().equals(Rol.VISUALIZADOR)) {
                usuario.creoHecho();
                this.usuarioRepository.save(usuario);
            }
            hecho.setUsuario(usuario);
        }

        if(hechoInputDTO.getMultimedia() != null) {
            hechoInputDTO.getMultimedia().forEach(m -> {
                Multimedia multimedia = new Multimedia(m.getDescripcion(), m.getUrl());
                if(!hecho.getMultimedia().contains(multimedia)) {
                    hecho.getMultimedia().add(multimedia);
                }
            });
        }

        this.hechosRepository.save(hecho);
        this.agregacionHechosRepository.save(HechoAgregacion.fromDinamica(hecho));

        return Mono.just(DinamicaHechoOutputDTO.toOutputDTO((hecho)));
    }

    // TODO: ACTUALIZAR EL UPDATE
    @Override
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudInput, Long idUsuario) {
        Usuario usuario = this.usuarioRepository.getById(idUsuario);
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            throw new IllegalArgumentException("Usuario no encontrado o no autorizado");
        }
        
        HechoDinamica hecho = this.hechosRepository.getById(idHecho);
        if(hecho == null) {
            throw new IllegalArgumentException("Hecho no encontrado");
        }

        Long idCategoria = solicitudInput.getIdCategoria();

        var ciudad = this.ciudadRepository.getByNombre(hecho.getCiudad().getNombre());
        if(ciudad == null) {
            var pais = this.paisRepository.getByName(hecho.getCiudad().getPaisOrigen().getNombre());
            if(pais == null) {
                pais = this.paisRepository.save(new Pais(hecho.getCiudad().getPaisOrigen().getNombre()));
            }
            ciudad = this.ciudadRepository.save(new Ciudad(hecho.getCiudad().getNombre(), pais));
        }

        SolicitudCambio solicitud = new SolicitudCambio.Builder(
                hecho.getId()
        ).build();

        this.solicitudCambioRepository.save(solicitud);

        return Mono.just(SolicitudCambioOutputDTO.toOutputDTO((solicitud)));
    }

    @Override
    public Mono<Boolean> manejarSolicitudCambio(Long idSolicitud, boolean aceptado) {
        SolicitudCambio solicitud = this.solicitudCambioRepository.getById(idSolicitud);
        if(solicitud == null) return Mono.just(true);

        if(aceptado) {
            this.solicitudCambioRepository.deleteById(solicitud.getIdHecho());
            Hecho hecho = this.hechosRepository.getById(solicitud.getIdHecho());
            // TODO: Actualizar Hecho, funcion de la clase hecho
            Mono.just(true);
        } else {
            this.solicitudCambioRepository.deleteById(idSolicitud);
            return Mono.just(true);
        }
        return Mono.just(false);
    }

    @Override
    // TODO agregar fecha de verificacion en un properties, no harcodeado
    public Mono<Void> verificacionDiariaHechos() {
        return Flux.fromIterable(this.hechosRepository.getAll())
                .flatMap(h -> {
                    if(ChronoUnit.DAYS.between((Temporal) h.getFechaCarga(), LocalDate.now()) >= 7) {
                        h.getSePuedeModificar(false);
                        this.hechosRepository.save(h);
                    }
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error al actualizar: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }
}