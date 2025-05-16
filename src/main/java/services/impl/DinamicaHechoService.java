package services.impl;

import models.dtos.LugarDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.*;
import models.entities.Utils.ParseFecha;
import models.repositories.ICategoriaRepository;
import models.repositories.IHechosRepository;
import models.repositories.IPaisRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class DinamicaHechoService {
    private static final Logger logger = LoggerFactory.getLogger(DinamicaHechoService.class);
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;

    public DinamicaHechoService(IHechosRepository hechosRepository, ICategoriaRepository coleccionRepository, IPaisRepository paisRepository) {
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = coleccionRepository;
        this.paisRepository = paisRepository;
    }

    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO, Long idUsuario) {
        // TODO: Se obtiene el usuario en base a su id
        Categoria categoria = this.categoriaRepository.obtenerCategoriaPorId(hechoInputDTO.getIdCategoria());
        Pais pais = this.paisRepository.obtenerPaisPorId(hechoInputDTO.getLugar().getIdPais());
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
        ).usuario(new Usuario("AA")).build();
        
        this.hechosRepository.guardarHecho(hecho);

        return this.toOutputDTO((hecho));
    }

    public HechoOutputDTO update(Long idHecho, HechoInputDTO hechoInputDTO, Long idUsuario) {
        // TODO: Obtener el usuario
        Usuario usuario = new Usuario("AA");
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            return null;
        }
        
        Hecho hecho = this.hechosRepository.obtenerHechoPorId(idHecho);
        if(hecho == null) {
            return null;
        }
        
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());

        Categoria categoria = this.categoriaRepository.obtenerCategoriaPorId(hechoInputDTO.getIdCategoria());
        hecho.setCategoria(categoria);

        Pais pais = this.paisRepository.obtenerPaisPorId(hechoInputDTO.getLugar().getIdPais());
        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );
        hecho.setLugar(lugar);

        hecho.setFechaAcontecimiento(ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()));

        this.hechosRepository.updateHecho(idHecho, hecho);

        return this.toOutputDTO((hecho));
    }

    // TODO agregar fecha de verificacion en un properties, no harcodeado
    public Mono<Void> verificacionDiariaHechos() {
        // TODO: Hacer un repositorio aparte para las fuentes dinamicas
        return Flux.fromIterable(this.hechosRepository.getAllHechos())
                .flatMap(h -> {
                    if(ChronoUnit.DAYS.between(h.getFechaCarga(), LocalDate.now()) >= 7) {
                        h.setSePuedeEditar(false);
                        this.hechosRepository.guardarHecho(h);
                    }
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error al actualizar: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }

    public HechoOutputDTO toOutputDTO(Hecho hecho) {
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getId());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setIdCategoria(hecho.getCategoria().getId());
        hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        hechoOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
        hechoOutputDTO.setIdEtiquetas(hecho.getEtiquetas()
                .stream()
                .map(Etiqueta::getId)
                .toList());
        hechoOutputDTO.setArchivosMultimedia(hecho.getMultimedia());


        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(hecho.getLugar().getLatitud());
        lugar.setLongitud(hecho.getLugar().getLongitud());
        lugar.setIdPais(hecho.getLugar().getPais().getId());

        hechoOutputDTO.setLugar(lugar);

        hechoOutputDTO.setIdUsuario(hecho.getUsuario().getId());
        return hechoOutputDTO;
    }
}
