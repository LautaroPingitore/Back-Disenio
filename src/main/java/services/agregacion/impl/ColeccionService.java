package services.agregacion.impl;

import models.dtos.input.ColeccionInputDTO;
import models.dtos.input.CriterioPertenenciaInputDTO;
import models.dtos.input.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.*;
import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.Criterios.CriterioSegunCategoria;
import models.entities.Agregacion.Criterios.CriterioSegunFecha;
import models.entities.Agregacion.Criterios.CriterioSegunLugar;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Pais;
import models.entities.Commons.Utils.ParseFecha;
import models.entities.Commons.Utils.StringToCargaOrigen;
import models.repositories.*;
import models.repositories.IColeccionRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import services.agregacion.IColeccionService;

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


    public ColeccionService(IColeccionRepository coleccionRepository, IHechosRepository hechosRepository,
            ICategoriaRepository categoriaRepository,IPaisRepository paisRepository) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    public void deleteById(String id) {
        Coleccion coleccion = this.coleccionRepository.getById(id);
        if (coleccion != null) {
            this.coleccionRepository.deleteById(coleccion.getId());
        }
    }

    @Override
    public Mono<PageOutputDTO> getAllColecciones(PageInputDTO paginacion) {
        List<ColeccionOutputDTO> colecciones = this.coleccionRepository
                .getAllByPage(paginacion)
                .stream()
                .map(ColeccionOutputDTO::toOutputDTO)
                .toList();

        return Mono.just(new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.coleccionRepository.countAll(),
                new ArrayList<>(colecciones)
        ));
    }

    @Override
    public Mono<ColeccionOutputDTO> create(ColeccionInputDTO coleccionInputDTO) {
        Coleccion coleccion = new Coleccion.Builder(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion()
        ).build();

        this.asignarCriteriosPertenenciaDTO(coleccion, coleccionInputDTO.getCriterios());

        if(!coleccion.getCriterios().isEmpty()) {
            coleccion.refactorizarHechosQueCumplenCriterios();
        }

        this.coleccionRepository.save(coleccion);

        return Mono.just(ColeccionOutputDTO.toOutputDTO(coleccion));
    }

    @Override
    public Mono<ColeccionOutputDTO> updateColeccion(ColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.getByTitulo(coleccion.getTitulo());

        if(coleccionExistente == null){
            return null;
        }

        coleccionExistente.setTitulo(coleccion.getTitulo());
        coleccionExistente.setDescripcion(coleccion.getDescripcion());

        coleccionExistente.getHechos().forEach(hechoExistente -> {
            var hecho = this.hechosRepository.getById(hechoExistente.getId());
            if (hecho != null) {
                coleccionExistente.agregarHecho(hecho);
            }
        });

        if(coleccion.getCriterios() != null) {
            this.asignarCriteriosPertenenciaDTO(coleccionExistente, coleccion.getCriterios());
        }

        return Mono.just(ColeccionOutputDTO.toOutputDTO(coleccionExistente));
    }

    @Override
    public Mono<PageOutputDTO> getAllHechosColeccion(String id, PageInputDTO paginacion, FiltroInputDTO filtroDTO) {
        Coleccion coleccion = this.coleccionRepository.getById(id);
        Categoria categoria = this.categoriaRepository.getById(filtroDTO.getIdCategoria().orElse(null));
        LocalDate fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().orElse(null));
        LocalDate fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().orElse(null));
        Pais pais = this.paisRepository.getById(filtroDTO.getIdPais().orElse(null));
        CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().orElse(null));

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, pais, enumOrigen);

        if (coleccion == null) {
            return null;
        }

        List<Hecho> hechosFiltrados = getHechosFiltered(paginacion, coleccion.getHechos(), filtro);
        List<HechoOutputDTO> hechosOutputDTO = hechosFiltrados.stream()
                .map(HechoOutputDTO::toOutputDTO)
                .toList();

        return Mono.just(new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.coleccionRepository.countAll(),
                new ArrayList<>(hechosOutputDTO)
        ));

    }

    @Override
    public List<Hecho> getHechosFiltered(PageInputDTO page, List<Hecho> hechos, FiltroHecho filtro) {

        List<Hecho> hechosFiltrados = hechos.stream().filter(filtro::cumpleConFiltros).toList();

        int starIndex = (page.getPage() - 1) * page.getLimit();
        int endIndex = Math.min(starIndex + page.getLimit(), hechosFiltrados.size());

        return hechosFiltrados.subList(starIndex, endIndex);
    }

    @Override
    public Mono<Void> refactorizarHechosColeccion() {
        return Flux.fromIterable(this.coleccionRepository.getAll())
                .flatMap(c -> {
                    c.refactorizarHechosQueCumplenCriterios();
                    this.hechosRepository.getHechosSinColeccion()
                            .forEach(h -> {
                                if (c.cumpleTodosLosCriterios(h)) {
                                    c.agregarHecho(h);
                                    if(!h.getEstaEnColeccion()) {
                                        h.setEstaEnColeccion(true);
                                        this.hechosRepository.save(h);
                                    }
                                }
                            });
                    this.coleccionRepository.save(c);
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
            var categoria = this.categoriaRepository.getById(id);
            if (categoria != null) {
                CriterioSegunCategoria criterio = new CriterioSegunCategoria(categoria);
                coleccion.agregarCriterio(criterio);
            }
        });

        c.getIdPaises().forEach(id -> {
            var pais = this.paisRepository.getById(id);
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
}
