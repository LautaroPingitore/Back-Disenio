package dinamica.services.impl;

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
import org.springframework.web.reactive.function.client.WebClient;
import utils.ParseFecha;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaHechoService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.List;

@Service
public class DinamicaHechoService implements IDinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IDinamicaHechoRepository hechosRepository;
    private IDCategoriaRepository categoriaRepository;
    private IDLugarRepository lugarRepository;
    private IDCiudadRepository ciudadRepository;
    private IDProvinciaRepository provinciaRepository;
    private IDLocalidadRepository localidadRepository;
    private IUsuarioRepository usuarioRepository;
    private ISolicitudCambioRepository solicitudCambioRepository;
    private IDSubscriptorRepository subscriptorRepository;

    public DinamicaHechoService(IDinamicaHechoRepository hechosRepository,
                                IDCategoriaRepository categoriaRepository,
                                IDLugarRepository lugarRepository,
                                IDCiudadRepository ciudadRepository,
                                IDProvinciaRepository provinciaRepository,
                                IDLocalidadRepository localidadRepository,
                                IUsuarioRepository usuarioRepository,
                                ISolicitudCambioRepository solicitudCambioRepository,
                                IDSubscriptorRepository subscriptorRepository
    ) {
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.lugarRepository = lugarRepository;
        this.ciudadRepository = ciudadRepository;
        this.provinciaRepository = provinciaRepository;
        this.localidadRepository = localidadRepository;
        this.usuarioRepository = usuarioRepository;
        this.solicitudCambioRepository = solicitudCambioRepository;
        this.subscriptorRepository = subscriptorRepository;
    }

    @Override
    public Mono<DinamicaHechoOutputDTO> create(DinamicaHechoInputDTO hechoInputDTO, Long idUsuario) {
        HechoDinamica hechoExistente = this.hechosRepository.findByTitulo(hechoInputDTO.getTitulo());
        if(hechoExistente != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un hecho con el título: " + hechoInputDTO.getTitulo()
            );
        }

        CategoriaD categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria().toLowerCase());
        if (categoria == null) {
            categoria = new CategoriaD();
            categoria.setNombre(hechoInputDTO.getCategoria().toLowerCase());
            categoria = this.categoriaRepository.save(categoria);
        }

        LugarD lugar = this.manejarLugar(hechoInputDTO.getLugar());

        List<MultimediaD> multimedias = null;
        hechoInputDTO.getMultimedia().forEach(m -> {
            MultimediaD multimedia = new MultimediaD(m.getDescripcion(), m.getUrl());
            multimedias.add(multimedia);
        });

        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Usuario inexistente con el id: " + idUsuario
            );
        };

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
        this.notificar(hechoNuevo);

        return Mono.just(DinamicaHechoOutputDTO.from((hechoNuevo)));
    }

    @Override
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudInput, Long idUsuario) {
        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Usuario no encontrado"
            );
        }
        
        HechoDinamica hecho = this.hechosRepository.findById(idHecho).orElse(null);
        if(hecho == null || hecho.getUsuarioAnonimo() || hecho.getUsuario().getId() != idUsuario) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hecho no encontrado"
            );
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

        List<MultimediaD> multimedias = null;
        if(solicitudInput.getArchivosMultimedia() != null && !solicitudInput.getArchivosMultimedia().isEmpty()) {
            solicitudInput.getArchivosMultimedia().forEach(m -> {
                MultimediaD multimedia = new MultimediaD(m.getDescripcion(), m.getUrl());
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

        return Mono.just(SolicitudCambioOutputDTO.from((solicitud)));
    }

    @Override
    public Mono<DinamicaHechoOutputDTO> manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado) {
        var admin = this.usuarioRepository.findById(idAdmin).orElse(null);
        if(admin == null || !admin.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Administrador no existente"
            );
        }

        var solicitud = this.solicitudCambioRepository.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Solicitud no existente"
            );
        }
        if(solicitud.getResuelta()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Solicitud ya resuelta"
            );
        }

        var hechoAModificar = this.hechosRepository.findById(solicitud.getHecho().getId()).orElse(null);
        if(hechoAModificar == null) {
            this.solicitudCambioRepository.deleteAllByHecho_Id(solicitud.getHecho().getId());
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "El hecho se encuentra eliminado"
            );
        }

        var nuevoHecho = hechoAModificar.actualizarHecho(solicitud);

        this.hechosRepository.save(nuevoHecho);
        this.notificar(nuevoHecho);

        solicitud.setResuelta(true);
        this.solicitudCambioRepository.save(solicitud);

        return Mono.just(DinamicaHechoOutputDTO.from(nuevoHecho));
    }

    @Override
    public Mono<Void> verificacionDiariaHechos() {
        return Flux.fromIterable(this.hechosRepository.findAllBySePuedeModificarIsFalse())
                .flatMap(h -> {
                    if(ChronoUnit.DAYS.between((Temporal) h.getFechaCarga(), LocalDate.now()) >= 7) {
                        h.setSePuedeModificar(false);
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

    // Para tests
    @Override
    public Mono<String> importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS) {
        hechosInputDTOS.forEach(h -> {
            this.create(h, null);
        });

        return Mono.just("Se importaron correctamente los hechos");
    }

    public LugarD manejarLugar(DLugarInputDTO lugar) {
        var ciudad = lugar.getLocalidad().getCiudad();

        ProvinciaD provincia = null;
        provincia = this.provinciaRepository.findByNombre(ciudad.getProvincia());
        if(provincia == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Provincia no encontrada"
            );
        }


        CiudadD ciudadNueva = null;
        ciudadNueva = this.ciudadRepository.findByNombreAndProvincia_Id(ciudad.getNombre(), provincia.getId());
        if(ciudad == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Ciudad no encontrada"
            );
        }


        LocalidadD localidad = null;
        localidad = this.localidadRepository.findByNombreAndCiudad_Id(lugar.getLocalidad().getNombre(), ciudadNueva.getId());
        if(localidad == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Localidad no encontrada"
            );
        }

        LugarD lugarNuevo = new LugarD();
        lugarNuevo.setLatitud(lugar.getLatitud());
        lugarNuevo.setLongitud(lugar.getLongitud());
        lugarNuevo.setLocalidad(localidad);
        this.lugarRepository.save(lugarNuevo);

        return lugarNuevo;
    }

    // Metodos del Patron Publicacion Subscripcion
    @Override
    public void notificar(HechoDinamica h) {
        List<Subscriptor> subscriptores = this.subscriptorRepository.findAll();
        subscriptores.forEach(s -> {
            WebClient webClient = WebClient.create(s.getUrl());
            webClient.post()
                    .header(s.getHeader(), s.getToken())
                    // TODO: Agregar un header personalizado para identificar el publicador o podes mandar la url del publicador
                    .header("PUBLISHER", "DinamicaHechoService")
                    .body(Mono.just(DinamicaHechoOutputDTO.from(h)), DinamicaHechoOutputDTO.class)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .doOnError(error -> logger.error("Error notificando al subscriptor {}: {}", s.getUrl(), error.getMessage()))
                    .subscribe();
        });
    }

    @Override
    public Mono<Boolean> suscribir(SubscriptorInputDTO input) {
        Subscriptor subscriptor = new Subscriptor();
        subscriptor.setUrl(input.getUrl());
        subscriptor.setHeader(input.getHeader());
        subscriptor.setToken(input.getToken());
        this.subscriptorRepository.save(subscriptor);
        return Mono.just(true);
    }

    @Override
    public Mono<Boolean>  desuscribir(String url) {
        Subscriptor subscriptor = this.subscriptorRepository.findByUrl(url);
        if(subscriptor != null) {
            this.subscriptorRepository.deleteById(subscriptor.getId());
            return Mono.just(true);
        }
        return Mono.just(false);
    }
}