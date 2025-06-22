package services.agregacion.impl;

import models.dtos.input.agregacion.ColeccionInputDTO;
import models.dtos.input.agregacion.CriterioPertenenciaInputDTO;
import models.dtos.input.agregacion.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.agregacion.ColeccionOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.HechoAgregacionOutputDTO;
import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.Criterios.CriterioSegunCategoria;
import models.entities.Agregacion.Criterios.CriterioSegunFecha;
import models.entities.Agregacion.Criterios.CriterioSegunLugar;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Pais;
import models.entities.Commons.Utils.ParseFecha;
import models.entities.Commons.Utils.StringToCargaOrigen;
import models.repositories.agregacion.IColeccionRepository;
import models.repositories.agregacion.IAgregacionHechoRepository;
import models.repositories.general.ICategoriaRepository;
import models.repositories.general.IPaisRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import services.agregacion.IColeccionService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Profile("Agregacion")
@Service
public class ColeccionService implements IColeccionService {
    private static final Logger logger = LoggerFactory.getLogger(ColeccionService.class);

    private IColeccionRepository coleccionRepository;
    private IAgregacionHechoRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;


    public ColeccionService(IColeccionRepository coleccionRepository, IAgregacionHechoRepository hechosRepository,
            ICategoriaRepository categoriaRepository,IPaisRepository paisRepository) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    public Mono<ColeccionOutputDTO> create(ColeccionInputDTO coleccionInputDTO) {
        Coleccion coleccion = new Coleccion.Builder(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion()
        ).build();

        this.asignarCriteriosPertenenciaDTO(coleccion, coleccionInputDTO.getCriterios());

        Coleccion guardada = this.coleccionRepository.save(coleccion);

        List<HechoAgregacion> hechos = this.hechosRepository.getAllHechos();
        List<HechoAgregacion> hechosColeccion = hechos.stream()
                .filter(guardada::cumpleTodosLosCriterios)
                .peek(h -> {
                    h.agregarColeccion(guardada.getId());
                    this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
                    guardada.agregarHecho(h);
                })
                .toList();

        Coleccion coleccionFinal = this.coleccionRepository.save(guardada);

        return Mono.just(ColeccionOutputDTO.toOutputDTO(coleccionFinal));
    }

    @Override
    public Mono<ColeccionOutputDTO> getColeccionById(String id) {
        Coleccion coleccion = this.coleccionRepository.getById(id);
        if (coleccion == null || coleccion.getEliminado()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }
        return Mono.just(ColeccionOutputDTO.toOutputDTO(coleccion));
    }

    @Override
    public Mono<Void> deleteById(String id) {
        Coleccion coleccion = this.coleccionRepository.getById(id);
        Boolean eliminado = this.coleccionRepository.deleteById(id);

        if (!eliminado) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }

        coleccion.getHechos().forEach(h -> {
            h.eliminarColeccion(coleccion.getId());
            this.hechosRepository.save(h);
        });

        return Mono.empty();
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
    public Mono<ColeccionOutputDTO> update(String id, ColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.getById(id);

        if(coleccionExistente == null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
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
        if(coleccion == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }
        Categoria categoria = this.categoriaRepository.getById(filtroDTO.getIdCategoria().orElse(null));
        Date fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().orElse(null));
        Date fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().orElse(null));
        Pais pais = this.paisRepository.getById(filtroDTO.getIdPais().orElse(null));
        CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().orElse(null));

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, pais, enumOrigen);

        List<HechoAgregacion> hechosFiltrados = this.getHechosFiltered(paginacion, coleccion.getHechos(), filtro);
        List<HechoAgregacionOutputDTO> hechosOutputDTO = hechosFiltrados.stream()
                .map(HechoAgregacionOutputDTO::toOutputDTO)
                .toList();

        return Mono.just(new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.coleccionRepository.countAll(),
                new ArrayList<>(hechosOutputDTO)
        ));

    }

    @Override
    public List<HechoAgregacion> getHechosFiltered(PageInputDTO page, List<HechoAgregacion> hechos, FiltroHecho filtro) {

        List<HechoAgregacion> hechosFiltrados = hechos.stream().filter(filtro::cumpleConFiltros).toList();

        int starIndex = (page.getPage() - 1) * page.getLimit();
        int endIndex = Math.min(starIndex + page.getLimit(), hechosFiltrados.size());

        return hechosFiltrados.subList(starIndex, endIndex);
    }

    @Override
    public Mono<Void> refactorizarHechosColeccion() {
        return Flux.fromIterable(this.coleccionRepository.getAll())
                .flatMap(c -> {
                    var hechosViejos = c.getHechos();
                    c.refactorizarHechosQueCumplenCriterios();
                    var hechosRemovidos = Stream.concat(hechosViejos.stream(), c.getHechos().stream());

                    this.hechosRepository.getHechosSinColeccion()
                            .forEach(h -> {
                                if (c.cumpleTodosLosCriterios(h)) {
                                    c.agregarHecho(h);
                                    h.agregarColeccion(c.getId());
                                }
                            });
                    this.coleccionRepository.save(c);

                    hechosRemovidos.forEach(h -> {
                        h.eliminarColeccion(c.getId());
                        this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
                    });

                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error refactorizando colecciones: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }

    private void asignarCriteriosPertenenciaDTO(Coleccion coleccion, CriterioPertenenciaInputDTO c) {
        if(c.getCategorias() != null && !c.getCategorias().isEmpty()) {
            c.getCategorias().forEach(nombre -> {
                var categoria = this.categoriaRepository.getByName(nombre);
                if (categoria == null) {
                    categoria = this.categoriaRepository.save(new Categoria(nombre));
                }
                CriterioSegunCategoria criterio = new CriterioSegunCategoria(categoria);
                coleccion.agregarCriterio(criterio);
            });
        }

        if(c.getPaises() != null && !c.getPaises().isEmpty()) {
            c.getPaises().forEach(nombre -> {
                var pais = this.paisRepository.getByName(nombre);
                if (pais == null) {
                    pais = this.paisRepository.save(new Pais(nombre));
                }
                CriterioSegunLugar criterio = new CriterioSegunLugar(pais);
                coleccion.agregarCriterio(criterio);
            });
        }

        if(c.getFechas() != null && !c.getFechas().isEmpty()) {
            c.getFechas().forEach(rango -> {
                Date fechaInicio = ParseFecha.parseFecha(rango.getFechaInicio());
                Date fechaFin = ParseFecha.parseFecha(rango.getFechaFin());
                CriterioSegunFecha criterio = new CriterioSegunFecha(fechaInicio, fechaFin);
                coleccion.agregarCriterio(criterio);
            });
        }
    }

    // Para tests
    @Override
    public Mono<PageOutputDTO> getHechosTotales(PageInputDTO paginacion) {
        var data = this.hechosRepository.getAllByPage(paginacion, null);
        PageOutputDTO pag = new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.hechosRepository.countAll(),
                new ArrayList<>(data)
        );

        return Mono.just(pag);
    }
}
