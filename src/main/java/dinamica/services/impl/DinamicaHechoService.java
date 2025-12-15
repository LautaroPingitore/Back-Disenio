package dinamica.services.impl;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import _exceptions.UnauthorizedException;
import agregacion.models.dto.output.HechoAgregacionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import dinamica.models.dto.input.DLugarInputDTO;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.input.SubscriptorInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import dinamica.models.entities.*;
import dinamica.models.entities.pub_sub.Publicador;
import dinamica.models.entities.pub_sub.Subscriptor;
import dinamica.models.repositories.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.scheduler.Schedulers;
import utils.ParseFecha;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaHechoService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.List;

@Service
public class DinamicaHechoService implements IDinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IDinamicaHechoRepository hechosRepository;
    private IDCategoriaRepository categoriaRepository;
    private IDLugarRepository lugarRepository;
    private IUsuarioRepository usuarioRepository;
    private ISolicitudCambioRepository solicitudCambioRepository;
    private IDSubscriptorRepository subscriptorRepository;

    public DinamicaHechoService(IDinamicaHechoRepository hechosRepository,
                                IDCategoriaRepository categoriaRepository,
                                IDLugarRepository lugarRepository,
                                IUsuarioRepository usuarioRepository,
                                ISolicitudCambioRepository solicitudCambioRepository,
                                IDSubscriptorRepository subscriptorRepository
    ) {
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.lugarRepository = lugarRepository;
        this.usuarioRepository = usuarioRepository;
        this.solicitudCambioRepository = solicitudCambioRepository;
        this.subscriptorRepository = subscriptorRepository;
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public DinamicaHechoOutputDTO create(DinamicaHechoInputDTO hechoInputDTO, MultipartFile fichero) {
        HechoDinamica hechoExistente = this.hechosRepository.findByTitulo(hechoInputDTO.getTitulo());
        if(hechoExistente != null) {
            throw new ConflictException("Ya existe un hecho con el titulo: " + hechoInputDTO.getTitulo());
        }

        CategoriaD categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria().toLowerCase());
        if (categoria == null) {
            categoria = new CategoriaD();
            categoria.setNombre(hechoInputDTO.getCategoria().toLowerCase());
            categoria = this.categoriaRepository.save(categoria);
        }

        LugarD lugar = this.manejarLugar(hechoInputDTO.getLugar());

        List<MultimediaD> multimedias = new ArrayList<>();
        hechoInputDTO.getMultimedia().forEach(m -> {
            MultimediaD multimedia = new MultimediaD();
            multimedia.setDescripcion(m.getDescripcion());
            multimedia.setUrl(m.getUrl());
            multimedias.add(multimedia);
        });

        if(fichero != null && !fichero.isEmpty()) {
            try {
                byte[] bytesImagen = fichero.getBytes(); // Convertimos el archivo a bytes
                String tipoContenido = fichero.getContentType(); // "image/png", etc.

                // Creamos la entidad con los bytes dentro
                MultimediaD multimediaFoto = new MultimediaD(
                        null,
                        "Imagen subida",
                        bytesImagen,
                        tipoContenido
                );

                multimedias.add(multimediaFoto);
            } catch (IOException e) {
                throw new BadRequestException("Error al leer los bytes de la imagen");
            }
        }

        Usuario usuario = null;
        if(hechoInputDTO.getIdUsuario() != null) {
            usuario = this.usuarioRepository.findById(hechoInputDTO.getIdUsuario()).orElse(null);
            if(usuario == null) {
                throw new NotFoundException("Usuario no encontrado");
            };
            usuario.creoHecho();
            this.usuarioRepository.save(usuario);
        } else {
            hechoInputDTO.setPublicadoAnonimo(true);
        }

        var hechoNuevo = new HechoDinamica.Builder(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoria,
                lugar,
                ParseFecha.parseFecha(hechoInputDTO.getFecha())
        )
                .multimedia(multimedias)
                .usuario(usuario)
                .esAnonimo(hechoInputDTO.getPublicadoAnonimo())
                .build();

        this.hechosRepository.save(hechoNuevo);
        var dto = DinamicaHechoOutputDTO.from(hechoNuevo);
        dto.setIdUsuario(usuario != null ? usuario.getId() : null);
        dto.setAnonimo(hechoInputDTO.getPublicadoAnonimo());

        this.notificar(dto, true);

        return dto;
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public SolicitudCambioOutputDTO update(Long idHecho, SolicitudCambioInputDTO solicitudInput, Long idUsuario) {
        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            throw new NotFoundException("Usuario no encontrado");
        }
        
        HechoDinamica hecho = this.hechosRepository.findById(idHecho).orElse(null);
        if(hecho == null || !hecho.getUsuario().getId().equals(idUsuario)) {
            throw new NotFoundException("Hecho no encontrado");
        }

        LocalDate fechaCarga = hecho.getFechaCarga().toLocalDate();

        if (ChronoUnit.DAYS.between(fechaCarga, LocalDate.now()) >= 7) {
            hecho.setSePuedeModificar(false);
            this.hechosRepository.save(hecho);
            throw new BadRequestException("No se puede modificar el hecho despues de 7 dias de su creacion");
        }

        CategoriaD categoria = null;
        if(solicitudInput.getCategoria() != null && !solicitudInput.getCategoria().isEmpty()) {
            categoria = this.categoriaRepository.findByNombre(solicitudInput.getCategoria());
            if(categoria == null) {
                categoria = new CategoriaD();
                categoria.setNombre(solicitudInput.getCategoria());
                this.categoriaRepository.save(categoria);
            }
        }

        LugarD lugarNuevo = null;
        if(solicitudInput.getLugar() != null) {
            lugarNuevo = this.manejarLugar(solicitudInput.getLugar());
        }

        List<MultimediaD> multimedias = List.of();
        if(solicitudInput.getArchivosMultimedia() != null && !solicitudInput.getArchivosMultimedia().isEmpty()) {
            solicitudInput.getArchivosMultimedia().forEach(m -> {
                MultimediaD multimedia = new MultimediaD();
                multimedia.setDescripcion(m.getDescripcion());
                multimedia.setUrl(m.getUrl());
                multimedias.add(multimedia);
            });
        }

        SolicitudCambio solicitud = new SolicitudCambio.Builder(
                hecho
        )
                .titulo(solicitudInput.getTitulo())
                .descripcion(solicitudInput.getDescripcion())
                .categoria(categoria)
                .lugar(lugarNuevo)
                .fechaAcontecimiento(ParseFecha.parseFecha(solicitudInput.getFechaAcontecimiento()))
                .multimedia(multimedias)
                .build();

        this.solicitudCambioRepository.save(solicitud);

        return SolicitudCambioOutputDTO.from((solicitud));
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public PageOutputDTO getAllSolicitudes(Pageable paginacion, EstadoSolicitud estado) {
        Page<SolicitudCambio> sc;
        if(estado == null) {
            sc = this.solicitudCambioRepository.findAll(paginacion);
        } else {
            sc = this.solicitudCambioRepository.findAllByEstado(estado, paginacion);
        }

        return new PageOutputDTO(
                sc.getTotalPages(),
                sc.getTotalElements(),
                paginacion.getPageNumber(),
                sc.getContent().stream().map(SolicitudCambioOutputDTO::from).toList()
        );
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public DinamicaHechoOutputDTO manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado) {
        var admin = this.usuarioRepository.findById(idAdmin).orElse(null);
        if(admin == null || !admin.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new UnauthorizedException("Usuario no autorizado");
        }

        var solicitud = this.solicitudCambioRepository.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new NotFoundException("Solicitud no encontrada");
        }
        if(solicitud.getEstado().equals(EstadoSolicitud.APROBADA)) {
            throw new BadRequestException("Solicitud resuelta");
        }
        if(!aceptado) {
            solicitud.setEstado(EstadoSolicitud.RECHAZADA);
            this.solicitudCambioRepository.save(solicitud);
            return DinamicaHechoOutputDTO.from(solicitud.getHecho());
        }

        if(solicitud.getTitulo() != null) {
            var hechoMismoTitulo = this.hechosRepository.findByTitulo(solicitud.getTitulo());
            if(hechoMismoTitulo != null) {
                solicitud.setEstado(EstadoSolicitud.RECHAZADA);
                this.solicitudCambioRepository.save(solicitud);
                throw new ConflictException("Ya existe un hecho con el titulo: " + solicitud.getTitulo());
            }
        }

        var hechoAModificar = this.hechosRepository.findById(solicitud.getHecho().getId()).orElse(null);
        if(hechoAModificar == null) {
            this.solicitudCambioRepository.deleteAllByHecho_Id(solicitud.getHecho().getId());
            throw new NotFoundException("El hecho asociado a la solicitud no existe o fue eliminado");
        }

        var nuevoHecho = hechoAModificar.actualizarHecho(solicitud);

        this.hechosRepository.save(nuevoHecho);
        var dto = DinamicaHechoOutputDTO.from(nuevoHecho);
        this.notificar(dto, false);

        solicitud.setEstado(EstadoSolicitud.APROBADA);
        this.solicitudCambioRepository.save(solicitud);

        return dto;
    }

    @Override
    @Transactional("dinamicaTransactionManager")
    public Mono<Void> verificacionDiariaHechos() {
        return Mono.fromCallable(() -> this.hechosRepository.findAllBySePuedeModificarIsFalse())
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .filter(h -> {
                    LocalDate fechaCarga = h.getFechaCarga().toLocalDate();

                    return ChronoUnit.DAYS.between(fechaCarga, LocalDate.now()) >= 7;
                })
                .doOnNext(h -> {
                    h.setSePuedeModificar(false);
                })
                .collectList()
                .flatMap(modificados -> {
                    this.hechosRepository.saveAll(modificados);
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error al actualizar: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }

    // Para tests
    @Override
    @Transactional("dinamicaTransactionManager")
    public String importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS) {
        hechosInputDTOS.forEach(h -> this.create(h, null));
        return "Se importaron correctamente los " + hechosInputDTOS.size() +  " hechos";
    }

    public LugarD manejarLugar(DLugarInputDTO lugar) {
        LugarD lugarExistente = this.lugarRepository.findByLatitudAndLongitud(lugar.getLatitud(), lugar.getLongitud());
        if(lugarExistente == null) {
            lugarExistente = new LugarD();
            lugarExistente.setLatitud(lugar.getLatitud());
            lugarExistente.setLongitud(lugar.getLongitud());
            lugarExistente.setLocalidad(lugar.getLocalidad());
            lugarExistente.setCiudad(lugar.getCiudad());
            lugarExistente.setProvincia(lugar.getProvincia());
            lugarExistente = this.lugarRepository.save(lugarExistente);
        }
        return lugarExistente;
    }

    @Override
    public boolean estaSuscripto(String url) {
        Subscriptor existente = this.subscriptorRepository.findByUrl(url);
        if(existente != null) {
            return true;
        }
        return false;
    }

    // Metodos del Patron Publicacion Subscripcion
    @Override
    public void notificar(DinamicaHechoOutputDTO dto, boolean nuevo) {
        List<Subscriptor> subscriptores = this.subscriptorRepository.findAll();
        dto.setNuevo(nuevo);

        subscriptores.forEach(s -> {

            WebClient webClient = WebClient.create(s.getUrl());
            webClient.post()
                    .header(s.getHeader(), s.getToken())
                    .body(Mono.just(dto), DinamicaHechoOutputDTO.class)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .doOnError(error -> logger.error("Error notificando al subscriptor {}: {}", s.getUrl(), error.getMessage()))
                    .doOnSuccess(response -> logger.info("Notificación enviada al subscriptor {}", s.getUrl()))
                    .block();
        });
    }

    @Override
    public void suscribir(SubscriptorInputDTO input) {
        Subscriptor existente = this.subscriptorRepository.findByUrl(input.getUrl());
        if(existente != null) {
            throw new ConflictException("Ya existe un subscriptor con la url: " + input.getUrl());
        }

        Subscriptor subscriptor = new Subscriptor();
        subscriptor.setUrl(input.getUrl());
        subscriptor.setHeader(input.getHeader());
        subscriptor.setToken(input.getToken());
        this.subscriptorRepository.save(subscriptor);
    }

    @Override
    public void  desuscribir(String url) {
        Subscriptor subscriptor = this.subscriptorRepository.findByUrl(url);
        if(subscriptor == null) {
            throw new NotFoundException("No existe un subscriptor con la url: " + url);
        }
        this.subscriptorRepository.deleteById(subscriptor.getId());
    }
}