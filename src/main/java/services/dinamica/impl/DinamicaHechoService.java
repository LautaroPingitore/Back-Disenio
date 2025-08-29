package services.dinamica.impl;

import models.dtos.input.dinamica.DinamicaHechoInputDTO;
import models.dtos.input.dinamica.SolicitudCambioInputDTO;
import models.dtos.output.dinamica.DinamicaHechoOutputDTO;
import models.dtos.output.dinamica.SolicitudCambioOutputDTO;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.*;
import models.entities.Dinamica.HechoDinamica;
import models.entities.Dinamica.Rol;
import models.entities.Dinamica.SolicitudCambio;
import models.entities.Dinamica.Usuario;
import models.entities.Commons.Utils.ParseFecha;
import models.entities.Dinamica.clasesComunes.*;
import models.repositories.agregacion.IAgregacionHechoRepository;
import models.repositories.dinamica.IDinamicaHechoRepository;
import models.repositories.dinamica.ISolicitudCambioRepository;
import models.repositories.dinamica.IUsuarioRepository;
import models.repositories.dinamica.comunes.IDCategoriaRepository;
import models.repositories.dinamica.comunes.IDCiudadRepository;
import models.repositories.dinamica.comunes.IDEtiquetaRepository;
import models.repositories.dinamica.comunes.IDPaisRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import schedulers.dinamica.HechoScheduler;
import services.dinamica.IDinamicaHechoService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.Date;
import java.util.List;

@Profile("Dinamica")
@Service
public class DinamicaHechoService implements IDinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IAgregacionHechoRepository agregacionHechosRepository;
    private IDinamicaHechoRepository hechosRepository;
    private IDCategoriaRepository categoriaRepository;
    private IDCiudadRepository ciudadRepository;
    private IDPaisRepository paisRepository;
    private IUsuarioRepository usuarioRepository;
    private ISolicitudCambioRepository solicitudCambioRepository;
    private IDEtiquetaRepository etiquetaRepository;
    private HechoScheduler hechoScheduler;

    public DinamicaHechoService(IAgregacionHechoRepository agregacionHechosRepository,
                                IDinamicaHechoRepository hechosRepository,
                                IDCategoriaRepository coleccionRepository,
                                IDCiudadRepository ciudadRepository,
                                IDPaisRepository paisRepository,
                                IUsuarioRepository usuarioRepository,
                                ISolicitudCambioRepository solicitudCambioRepository,
                                IDEtiquetaRepository etiquetaRepository,
                                HechoScheduler hechoScheduler) {

        this.agregacionHechosRepository = agregacionHechosRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = coleccionRepository;
        this.ciudadRepository = ciudadRepository;
        this.paisRepository = paisRepository;
        this.usuarioRepository = usuarioRepository;
        this.solicitudCambioRepository = solicitudCambioRepository;
        this.etiquetaRepository = etiquetaRepository;
        this.hechoScheduler = hechoScheduler;
    }

    @Override
    public Mono<DinamicaHechoOutputDTO> create(DinamicaHechoInputDTO hechoInputDTO, Long idUsuario) {
        var hechoExistente = this.hechosRepository.findByTitulo(hechoInputDTO.getTitulo());
        if(hechoExistente != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe un hecho con el título: " + hechoInputDTO.getTitulo()
            );
        }

        var categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria().toLowerCase());
        if (categoria == null) {
            categoria = new CategoriaD();
            categoria.setNombre(hechoInputDTO.getCategoria().toLowerCase());
            categoria = this.categoriaRepository.save(categoria);
        }

        var pais = this.paisRepository.findByNombre(hechoInputDTO.getCiudad().getPaisOrigen());
        if(pais == null) {
            pais = new PaisD();
            pais.setNombre(hechoInputDTO.getCiudad().getPaisOrigen());
            pais = this.paisRepository.save(pais);
        }

        var ciudad = this.ciudadRepository.findByNombreAndPaisOrigen_Id(hechoInputDTO.getCiudad().getNombre(), pais.getId());
        if(ciudad == null) {
            ciudad = new CiudadD();
            ciudad.setNombre(hechoInputDTO.getCiudad().getNombre());
            ciudad.setPaisOrigen(pais);
            ciudad = this.ciudadRepository.save(ciudad);
        }

        HechoDinamica hecho = new HechoDinamica();
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(categoria);
        hecho.setCiudad(ciudad);
        hecho.setFechaAcontecimiento(ParseFecha.parseFecha(hechoInputDTO.getFecha()));
        hecho.setFechaCarga(new Date());

        if(hechoInputDTO.getEtiquetas() != null) {
            hechoInputDTO.getEtiquetas().forEach(e -> {
                var etiqueta = this.etiquetaRepository.findByNombre(e);
                if(etiqueta == null) {
                    etiqueta = new EtiquetaD();
                    etiqueta.setNombre(e);
                    etiqueta = this.etiquetaRepository.save(etiqueta);
                }
                if(!hecho.getEtiquetas().contains(etiqueta)) {
                    hecho.getEtiquetas().add(etiqueta);
                }
            });
        }

        if(idUsuario != null) {
            Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
            if(usuario == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Usuario inexistente con el id: " + idUsuario
                );
            }
            if(usuario.getRol().equals(Rol.REGISTRADO)) {
                usuario.creoHecho();
                this.usuarioRepository.save(usuario);
            }
            hecho.setUsuario(usuario);
            hecho.setUsuarioAnonimo(hechoInputDTO.getPublicadoAnonimo());
        }

        if(hechoInputDTO.getMultimedia() != null) {
            hechoInputDTO.getMultimedia().forEach(m -> {
                MultimediaD multimedia = new MultimediaD(m.getDescripcion(), m.getUrl());
                if(!hecho.getMultimedia().contains(multimedia)) {
                    hecho.getMultimedia().add(multimedia);
                }
            });
        }

        this.hechosRepository.save(hecho);
        //this.agregacionHechosRepository.save(HechoAgregacion.fromDinamica(hecho));

        if(!hechoInputDTO.getPublicadoAnonimo() && hecho.getUsuario() != null) this.hechoScheduler.cambiarPosibilidadEdicion(hecho);

        return Mono.just(DinamicaHechoOutputDTO.toOutputDTO((hecho)));
    }

    @Override
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudInput, Long idUsuario) {
        Usuario usuario = this.usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Usuario no encontrado"
            );
        }
        
        HechoDinamica hecho = this.hechosRepository.getById(idHecho);
        if(hecho == null || hecho.getUsuarioAnonimo()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hecho no encontrado"
            );
        }

        SolicitudCambio solicitud = new SolicitudCambio();
        solicitud.setHecho(hecho);
        solicitud.setResuelta(false);

        if(solicitudInput.getTitulo() != null) solicitud.setTitulo(solicitudInput.getTitulo());
        if(solicitudInput.getDescripcion() != null) solicitud.setDescripcion(solicitudInput.getDescripcion());

        if(solicitudInput.getCategoria() != null) {
            var categoria = this.categoriaRepository.findByNombre(solicitudInput.getCategoria());
            if(categoria == null) {
                categoria = new CategoriaD();
                categoria.setNombre(solicitudInput.getCategoria());
                this.categoriaRepository.save(categoria);
            }
            solicitud.setCategoria(categoria);
        }

        if(solicitudInput.getCiudad() != null) {
            var pais = this.paisRepository.findByNombre(solicitudInput.getCiudad().getPaisOrigen());
            if(pais == null) {
                pais = new PaisD();
                pais.setNombre(solicitudInput.getCiudad().getPaisOrigen());
                pais = this.paisRepository.save(pais);
            }

            var ciudad = this.ciudadRepository.findByNombreAndPaisOrigen_Id(solicitudInput.getCiudad().getNombre(), pais.getId());
            if(ciudad == null) {
                ciudad = new CiudadD();
                ciudad.setNombre(solicitudInput.getCiudad().getNombre());
                ciudad.setPaisOrigen(pais);
                ciudad = this.ciudadRepository.save(ciudad);
            }

            solicitud.setCiudad(ciudad);
        }

        if(solicitudInput.getFechaAcontecimiento() != null) {
            solicitud.setFechaAcontecimiento(ParseFecha.parseFecha(solicitudInput.getFechaAcontecimiento()));
        }

        if(solicitudInput.getEtiquetas() != null && !solicitudInput.getEtiquetas().isEmpty()) {
            var etiquetas = solicitudInput.getEtiquetas().stream();
            etiquetas.forEach(e -> {
               var eti = this.etiquetaRepository.findByNombre(e);
               if(eti == null) {
                   eti = new EtiquetaD();
                   eti.setNombre(e);
                   eti = this.etiquetaRepository.save(eti);
               }
               solicitud.getEtiquetas().add(eti);
            });
        }

        if(solicitudInput.getArchivosMultimedia() != null && !solicitudInput.getArchivosMultimedia().isEmpty()) {
            var archivos = solicitudInput.getArchivosMultimedia().stream();
            archivos.forEach(a -> {
               var archivo = new MultimediaD(a.getDescripcion(), a.getUrl());
               solicitud.getMultimedia().add(archivo);
            });
        }

        this.solicitudCambioRepository.save(solicitud);

        return Mono.just(SolicitudCambioOutputDTO.toOutputDTO((solicitud)));
    }

    @Override
    public Mono<Boolean> manejarSolicitudCambio(Long idSolicitud, boolean aceptado) {
        SolicitudCambio solicitud = this.solicitudCambioRepository.findById(idSolicitud).orElse(null);
        if(solicitud == null)  {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Solicitud no encontrada"
            );
        }

        if(aceptado) {
            this.solicitudCambioRepository.deleteById(idSolicitud);
            HechoDinamica hecho = this.hechosRepository.findById(solicitud.getHecho().getId()).orElse(null);

            hecho.actualizarHecho(solicitud);
            this.hechosRepository.save(hecho);

            //this.agregacionHechosRepository.save(HechoAgregacion.fromDinamica(hecho));

            return Mono.just(true);
        } else {
            this.solicitudCambioRepository.deleteById(idSolicitud);
            return Mono.just(true);
        }
    }



    @Override
    // TODO agregar fecha de verificacion en un properties, no harcodeado
    public Mono<Void> verificacionDiariaHechos() {
        return Flux.fromIterable(this.hechosRepository.getHechosEditables())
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

    @Override
    public Mono<Void> actualizarEdicion(HechoDinamica hecho) {
        hecho.setSePuedeModificar(false);
        this.hechosRepository.save(hecho);
        //this.agregacionHechosRepository.save(HechoAgregacion.fromDinamica(hecho));
        return Mono.empty();
    }

    @Override
    public Mono<DinamicaHechoOutputDTO> manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado) {
        var admin = this.usuarioRepository.findById(idAdmin).orElse(null);
        if(admin == null || !admin.getRol().equals(Rol.ADMINISTRADOR)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Administrador no existente"
            );
        }

        var solicitud = this.solicitudCambioRepository.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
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
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El hecho se encuentra eliminado"
            );
            // TODO: Funcion en el repo de solicitud para eliminar las solicitudes en base a un idHecho
        }

        var nuevoHecho = hechoAModificar.actualizarHecho(solicitud);
        this.hechosRepository.save(nuevoHecho);

        HechoAgregacion hechoAgregacion = this.agregacionHechosRepository.getByOrigen(
                CargaOrigen.DINAMICA,
                nuevoHecho.getId()
        );
//        this.agregacionHechosRepository.update(
//                HechoAgregacion.fromDinamica(nuevoHecho),
//                hechoAgregacion.getId(),
//                CargaOrigen.DINAMICA
//        );
        solicitud.setResuelta(true);
        this.solicitudCambioRepository.save(solicitud);

        return Mono.just(DinamicaHechoOutputDTO.toOutputDTO(nuevoHecho));
    }

    // Para tests
    @Override
    public Mono<String> importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS) {
        hechosInputDTOS.forEach(h -> {
            this.create(h, null);
        });

        return Mono.just("Se importaron correctamente los hechos");
    }
}