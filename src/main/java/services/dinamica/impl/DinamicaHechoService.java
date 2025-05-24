package services.dinamica.impl;

import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.*;
import models.entities.Utils.ParseFecha;
import models.repositories.ICategoriaRepository;
import models.repositories.IHechosRepository;
import models.repositories.IPaisRepository;
import models.repositories.IUsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaHechoService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class DinamicaHechoService implements IDinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;
    private IUsuarioRepository usuarioRepository;

    public DinamicaHechoService(IHechosRepository hechosRepository,
                                ICategoriaRepository coleccionRepository,
                                IPaisRepository paisRepository,
                                IUsuarioRepository usuarioRepository) {

        this.hechosRepository = hechosRepository;
        this.categoriaRepository = coleccionRepository;
        this.paisRepository = paisRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Mono<HechoOutputDTO> create(HechoInputDTO hechoInputDTO, Long idUsuario) {

        Categoria categoria = this.categoriaRepository.getById(hechoInputDTO.getIdCategoria());
        Pais pais = this.paisRepository.getById(hechoInputDTO.getLugar().getIdPais());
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

        return Mono.just(HechoOutputDTO.toOutputDTO((hecho)));
    }

    @Override
    public Mono<HechoOutputDTO> update(Long idHecho, HechoInputDTO hechoInputDTO, Long idUsuario) {
        Usuario usuario = this.usuarioRepository.getById(idUsuario);
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            return null;
        }
        
        Hecho hecho = this.hechosRepository.getById(idHecho);
        if(hecho == null) {
            return null;
        }
        
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());

        Categoria categoria = this.categoriaRepository.getById(hechoInputDTO.getIdCategoria());
        hecho.setCategoria(categoria);

        Pais pais = this.paisRepository.getById(hechoInputDTO.getLugar().getIdPais());
        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );
        hecho.setLugar(lugar);

        hecho.setFechaAcontecimiento(ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()));

        this.hechosRepository.save(hecho);

        return Mono.just(HechoOutputDTO.toOutputDTO((hecho)));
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
