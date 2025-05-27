package services.dinamica.impl;

import models.dtos.input.HechoInputDTO;
import models.dtos.input.SolicitudCambioInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.SolicitudCambioOutputDTO;
import models.entities.*;
import models.entities.Utils.ParseFecha;
import models.repositories.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaHechoService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;

@Service
public class DinamicaHechoService implements IDinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IHechosRepository agregacionHechosRepository;
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;
    private IUsuarioRepository usuarioRepository;
    private ISolicitudCambioRepository solicitudCambioRepository;

    public DinamicaHechoService(@Qualifier("hechosRepository") IHechosRepository agregacionHechosRepository,
                                @Qualifier("dinamicaHechoRepository") IHechosRepository hechosRepository,
                                ICategoriaRepository coleccionRepository,
                                IPaisRepository paisRepository,
                                IUsuarioRepository usuarioRepository,
                                ISolicitudCambioRepository solicitudCambioRepository) {

        this.agregacionHechosRepository = agregacionHechosRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = coleccionRepository;
        this.paisRepository = paisRepository;
        this.usuarioRepository = usuarioRepository;
        this.solicitudCambioRepository = solicitudCambioRepository;
    }

    @Override
    public Mono<HechoOutputDTO> create(HechoInputDTO hechoInputDTO, Long idUsuario) {

        var categoria = this.categoriaRepository.getByName(hechoInputDTO.getNombreCategoria().toLowerCase());
        if (categoria == null) {
            categoria = this.categoriaRepository.save(new Categoria(hechoInputDTO.getNombreCategoria()));
        }

        var pais = this.paisRepository.getByName(hechoInputDTO.getLugar().getPais().toLowerCase());
        if(pais == null) {
            pais = this.paisRepository.save(new Pais(hechoInputDTO.getLugar().getPais()));
        }

        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );

        Hecho hecho = new Hecho.Builder(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoria,
                lugar,
                ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()),
                CargaOrigen.CARGA_CONTRIBUYENTE
        ).build();

        if(idUsuario != null) {
            Usuario usuario = this.usuarioRepository.getById(idUsuario);
            if(usuario == null) return null;
            hecho.setUsuario(usuario);
        }

        this.hechosRepository.save(hecho);
        this.agregacionHechosRepository.save(hecho);

        return Mono.just(HechoOutputDTO.toOutputDTO((hecho)));
    }

    @Override
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudInput, Long idUsuario) {
        Usuario usuario = this.usuarioRepository.getById(idUsuario);
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            return null;
        }

        if(!solicitudInput.tieneAlMenosUnAtributo()) {
            return null;
        }
        
        Hecho hecho = this.hechosRepository.getById(idHecho);
        if(hecho == null) {
            return null;
        }

        String nuevoTitulo = null;
        if(solicitudInput.getTitulo().isPresent()){
            nuevoTitulo = solicitudInput.getTitulo().get();
        }

        String descripcion = null;
        if (solicitudInput.getDescripcion().isPresent()) {
            descripcion = solicitudInput.getDescripcion().get();
        }

        Long idCategoria = null;
        if(solicitudInput.getIdCategoria().isPresent()) {
            idCategoria = solicitudInput.getIdCategoria().get();
        }

        Lugar nuevoLugar = null;
        if(solicitudInput.getLugar().isPresent()) {
            var pais = this.paisRepository.getByName(solicitudInput.getLugar().get().getPais());
            if(pais == null) {

                pais = this.paisRepository.save(new Pais(solicitudInput.getLugar().get().getPais()));
            }
            Lugar lugar = new Lugar(
                    solicitudInput.getLugar().get().getLatitud(),
                    solicitudInput.getLugar().get().getLongitud(),
                    pais
            );
            nuevoLugar = lugar;
        }

        String nuevaFecha = null;
        if(solicitudInput.getFechaAcontecimiento().isPresent()) {
            nuevaFecha = solicitudInput.getFechaAcontecimiento().get();
        }

        List<Long> idEtiqutas = null;
        if(solicitudInput.getIdEtiquetas().isPresent()) {
            idEtiqutas = solicitudInput.getIdEtiquetas().get();
        }

        List<String> multimedia = null;
        if(solicitudInput.getArchivosMultimedia().isPresent()) {
            multimedia = solicitudInput.getArchivosMultimedia().get();
        }

        SolicitudCambio solicitud = new SolicitudCambio(hecho.getId(), nuevoTitulo, descripcion, idCategoria, nuevoLugar, nuevaFecha, idEtiqutas, multimedia);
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
        return Flux.fromIterable(this.hechosRepository.getAllHechos())
                .flatMap(h -> {
                    if(ChronoUnit.DAYS.between(h.getFechaCarga(), LocalDate.now()) >= 7) {
                        h.setSePuedeEditar(false);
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