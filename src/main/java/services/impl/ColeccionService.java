package services.impl;

import models.dtos.LugarDTO;
import models.dtos.input.ColeccionInputDTO;
import models.dtos.input.CriterioPertenenciaInputDTO;
import models.dtos.input.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.*;
import models.entities.Criterios.CriterioSegunCategoria;
import models.entities.Criterios.CriterioSegunFecha;
import models.entities.Criterios.CriterioSegunLugar;
import models.entities.Utils.ParseFecha;
import models.entities.Utils.StringToCargaOrigen;
import models.repositories.*;
import models.repositories.implemnets.ColeccionRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import services.IColeccionService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ColeccionService implements IColeccionService {
    private static final Logger logger = LoggerFactory.getLogger(ColeccionService.class);

    private IColeccionRepository coleccionRepository;
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;


    public ColeccionService(ColeccionRepository coleccionRepository, IHechosRepository hechosRepository,
            ICategoriaRepository categoriaRepository,       IPaisRepository paisRepository) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    public void eliminarColeccion(Long id) {
        Coleccion coleccion = this.coleccionRepository.obtenerColeccionPorId(id);
        if (coleccion != null) {
            this.coleccionRepository.eliminarColeccion(coleccion);
        }
    }

    @Override
    public Mono<PageOutputDTO> getAllColecciones(PageInputDTO paginacion) {
        List<ColeccionOutputDTO> colecciones = this.coleccionRepository.
                obtenerColecciones()
                .stream()
                .map(this::toOutputDTOColeccion)
                .toList();

        return Mono.just(new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.coleccionRepository.countAll(),
                new ArrayList<>(colecciones)
        ));
    }

    @Override
    public Mono<ColeccionOutputDTO> crear(ColeccionInputDTO coleccionInputDTO) {
        Coleccion coleccion = new Coleccion.Builder(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion()
        ).build();

        coleccionInputDTO.getIdHechos().forEach(id -> {
            var hecho = this.hechosRepository.obtenerHechoPorId(id);
            if (hecho != null) {
                coleccion.agregarHecho(hecho);
            }
        });

        this.asignarCriteriosPertenenciaDTO(coleccion, coleccionInputDTO.getCriterios());

        if(!coleccion.getCriterios().isEmpty()) {
            coleccion.refactorizarHechosQueCumplenCriterios();
        }

        this.coleccionRepository.guardarColeccion(coleccion);

        return Mono.just(toOutputDTOColeccion(coleccion));
    }

    @Override
    public Mono<ColeccionOutputDTO> updateColeccion(ColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.obtenerColeccionPorTitulo(coleccion.getTitulo());

        if(coleccionExistente == null){
            return null;
        }

        coleccionExistente.setTitulo(coleccion.getTitulo());
        coleccionExistente.setDescripcion(coleccion.getDescripcion());

        coleccionExistente.getHechos().forEach(hechoExistente -> {
            var hecho = this.hechosRepository.obtenerHechoPorId(hechoExistente.getId());
            if (hecho != null) {
                coleccionExistente.agregarHecho(hecho);
            }
        });

        if(coleccion.getCriterios() != null) {
            this.asignarCriteriosPertenenciaDTO(coleccionExistente, coleccion.getCriterios());
        }

        return Mono.just(this.toOutputDTOColeccion(coleccionExistente));
    }

    @Override
    public Mono<PageOutputDTO> getAllHechosColeccion(Long id, PageInputDTO paginacion, FiltroInputDTO filtroDTO) {
        Coleccion coleccion = this.coleccionRepository.obtenerColeccionPorId(id);
        Categoria categoria = this.categoriaRepository.obtenerCategoriaPorId(filtroDTO.getIdCategoria().orElse(null));
        LocalDate fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().orElse(null));
        LocalDate fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().orElse(null));
        Pais pais = this.paisRepository.obtenerPaisPorId(filtroDTO.getIdPais().orElse(null));
        CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().orElse(null));

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, pais, enumOrigen);

        if (coleccion == null) {
            return null;
        }

        List<Hecho> hechosFiltrados = obtenerHechosFiltrados(paginacion, coleccion.getHechos(), filtro);
        List<HechoOutputDTO> hechosOutputDTO = hechosFiltrados.stream()
                .map(this::toOutputDTOHecho)
                .toList();

        return Mono.just(new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.coleccionRepository.countAll(),
                new ArrayList<>(hechosOutputDTO)
        ));

    }

    @Override
    public List<Hecho> obtenerHechosFiltrados(PageInputDTO page, List<Hecho> hechos, FiltroHecho filtro) {

        List<Hecho> hechosFiltrados = hechos.stream().filter(filtro::cumpleConFiltros).toList();

        int starIndex = (page.getPage() - 1) * page.getLimit();
        int endIndex = Math.min(starIndex + page.getLimit(), hechosFiltrados.size());

        return hechosFiltrados.subList(starIndex, endIndex);
    }

    @Override
    public Mono<Void> refactorizarHechosColeccion() {
        return Flux.fromIterable(this.coleccionRepository.obtenerColecciones())
                .flatMap(c -> {
                    c.refactorizarHechosQueCumplenCriterios();
                    this.coleccionRepository.guardarColeccion(c);
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error refactorizando colecciones: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }


    private void asignarCriteriosPertenenciaDTO(Coleccion coleccion, CriterioPertenenciaInputDTO c) {
        c.getIdCategorias().forEach(id -> {
            var categoria = this.categoriaRepository.obtenerCategoriaPorId(id);
            if (categoria != null) {
                CriterioSegunCategoria criterio = new CriterioSegunCategoria(categoria);
                coleccion.agregarCriterio(criterio);
            }
        });

        c.getIdPaises().forEach(id -> {
            var pais = this.paisRepository.obtenerPaisPorId(id);
            if (pais != null) {
                CriterioSegunLugar criterio = new CriterioSegunLugar(pais);
                coleccion.agregarCriterio(criterio);
            }
        });

        if(c.getFechas() != null) {
            var fecha = c.getFechas();
            LocalDate fechaInicio = ParseFecha.parseFecha(fecha.getFechaInicio());
            LocalDate fechaFin = ParseFecha.parseFecha(fecha.getFechaFin());
            CriterioSegunFecha criterio = new CriterioSegunFecha(fechaInicio, fechaFin);
            coleccion.agregarCriterio(criterio);
        }
    }

    private ColeccionOutputDTO toOutputDTOColeccion(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();

        coleccionOutputDTO.setIdColeccion(coleccion.getId());
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());

        coleccionOutputDTO.setHechos(new ArrayList<>());
        coleccion.getHechos().forEach(hecho -> {
            var hechoOutputDTO = this.toOutputDTOHecho(hecho);
            coleccionOutputDTO.getHechos().add(hechoOutputDTO);
        });

        return coleccionOutputDTO;

    }

    private HechoOutputDTO toOutputDTOHecho(Hecho hecho) {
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
        return hechoOutputDTO;
    }
}
