package services.agregacion.impl;

import models.dtos.input.agregacion.ColeccionInputDTO;
import models.dtos.input.agregacion.CriterioPertenenciaInputDTO;
import models.dtos.input.agregacion.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.input.agregacion.UpdateColeccionInputDTO;
import models.dtos.output.agregacion.ColeccionOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.HechoAgregacionOutputDTO;
import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.Consenso.*;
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
import models.entities.Commons.Utils.StringToModoNavegacion;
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

import java.util.*;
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
    private Map<String, ConsensoBasico> estrategiasConsenso = Map.of(
            "MULTIPLESMENCIONES", new MultiplesMenciones(),
            "MAYORIASIMPLE", new MayoriaSimple(),
            "ABSOLUTA", new Absoluta()
    );


    public ColeccionService(IColeccionRepository coleccionRepository, IAgregacionHechoRepository hechosRepository,
            ICategoriaRepository categoriaRepository,IPaisRepository paisRepository) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    public Mono<ColeccionOutputDTO> create(ColeccionInputDTO coleccionInputDTO) {
        var tituloExistente = this.coleccionRepository.getByTitulo(coleccionInputDTO.getTitulo());
        if(tituloExistente != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Titulo existente"
            );
        }

        var fuentes = new ArrayList<CargaOrigen>();
        coleccionInputDTO.getFuentes().forEach(f -> {
            CargaOrigen fuente = StringToCargaOrigen.ParsearCargaOrigen(f.toUpperCase().replaceAll(" ", ""));
            if (fuente == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Fuente no valida (Valores validos: Dinamica, , Estatica, Proxy)"
                );
            }
            fuentes.add(fuente);
        });

        Coleccion coleccion = new Coleccion.Builder(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion(),
                fuentes
        ).build();

        if(coleccionInputDTO.getMetodoConsenso() != null) {
            var estartegia = coleccionInputDTO.getMetodoConsenso().toUpperCase().replaceAll(" ", "");
            ConsensoBasico metodo = this.estrategiasConsenso.get(estartegia);
            if(metodo == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Metodo de consenso no valido (Valores validos: Multiples Menciones, Mayoria Simple, Absoluta)"
                );
            }

            coleccion.setMetodoConsenso(metodo);
        }

        this.asignarCriteriosPertenenciaDTO(coleccion, coleccionInputDTO.getCriterios());

        Coleccion guardada = this.coleccionRepository.save(coleccion);

        this.agregarHechos(guardada);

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
            this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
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
    public Mono<ColeccionOutputDTO> update(String id, UpdateColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.getById(id);
        if(coleccionExistente == null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }

        if(coleccion.getTitulo() != null) {
            var tituloExistente = this.coleccionRepository.getByTitulo(coleccion.getTitulo());
            if(tituloExistente != null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Titulo ya Existente"
                );
            }
            coleccionExistente.setTitulo(coleccion.getTitulo());
        }

        if(coleccion.getDescripcion() != null) {
            coleccionExistente.setDescripcion(coleccion.getDescripcion());
        }

        if(coleccion.getCriterios() != null) {
            var hechosViejos = coleccionExistente.getHechos();

            this.asignarCriteriosPertenenciaDTO(coleccionExistente, coleccion.getCriterios());
            coleccionExistente.refactorizarHechosQueCumplenCriterios();

            var hechosEliminados = hechosViejos.stream()
                    .filter(h -> !coleccionExistente.getHechos().contains(h))
                    .collect(Collectors.toList());

            this.hechosRepository.getHechosSinColeccion()
                    .forEach(h -> {
                        if (coleccionExistente.getFuentes().contains(h.getCargaOrigen())
                                && coleccionExistente.cumpleTodosLosCriterios(h)
                                && !coleccionExistente.estaEnColeccion(h.getId())) {
                            h.agregarColeccion(coleccionExistente.getId());
                            coleccionExistente.agregarHecho(h);
                            this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
                        }
                    });
            this.coleccionRepository.save(coleccionExistente);

            if(!hechosViejos.isEmpty()) this.actualizarHechosEliminados(hechosEliminados, coleccionExistente.getId());

            this.agregarHechos(coleccionExistente);
        }

        if(coleccion.getFuentes() != null && !coleccion.getFuentes().isEmpty()) {
            var fuentes = new ArrayList<CargaOrigen>();
            coleccion.getFuentes().forEach(f -> {
                CargaOrigen fuente = StringToCargaOrigen.ParsearCargaOrigen(f.toUpperCase().replaceAll(" ", ""));
                if (fuente == null) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Fuente no valida (Valores validos: Dinamica, Estatica, Proxy)"
                    );
                }
                fuentes.add(fuente);
            });

            coleccionExistente.setFuentes(fuentes);

            var hechosViejos = coleccionExistente.getHechos();
            coleccionExistente.refactorizarHechosQueCumplenCriterios();
            var hechosRemovidos = hechosViejos.stream()
                    .filter(h -> !coleccionExistente.getHechos().contains(h))
                    .collect(Collectors.toList());

            this.hechosRepository.getHechosSinColeccion()
                    .forEach(h -> {
                        if (coleccionExistente.getFuentes().contains(h.getCargaOrigen())
                                && coleccionExistente.cumpleTodosLosCriterios(h)
                                && !coleccionExistente.estaEnColeccion(h.getId())) {
                            h.agregarColeccion(coleccionExistente.getId());
                            coleccionExistente.agregarHecho(h);
                            this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
                        }
                    });
            this.coleccionRepository.save(coleccionExistente);

            this.actualizarHechosEliminados(hechosRemovidos, coleccionExistente.getId());
        }

        if(coleccion.getMetodoConsenso() != null) {
            var estartegia = coleccion.getMetodoConsenso().toUpperCase().replaceAll(" ", "");
            ConsensoBasico metodo = this.estrategiasConsenso.get(estartegia);
            if(metodo == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Metodo de consenso no valido (Valores validos: Multiples Menciones, Mayoria Simple, Absoluta)"
                );
            }

            coleccionExistente.setMetodoConsenso(metodo);
        }

        this.coleccionRepository.save(coleccionExistente);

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
        Categoria categoria = this.categoriaRepository.getByName(filtroDTO.getCategoria().orElse(null));
        Date fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().orElse(null));
        Date fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().orElse(null));
        Pais pais = this.paisRepository.getByName(filtroDTO.getPais().orElse(null));
        CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().orElse(null));
        ModoNavegacion modoNavegacion = StringToModoNavegacion.ParsearModoNavegacion(filtroDTO.getModoNavegacion().orElse(null));

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, pais, enumOrigen, modoNavegacion);
        if(modoNavegacion != null && modoNavegacion.equals(ModoNavegacion.CURADA)) {
            coleccion.consensuar();
        }

        List<HechoAgregacion> hechosFiltrados = this.getHechosFiltered(paginacion, coleccion.getHechosDisponibles(), filtro);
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
                    var hechosRemovidos = hechosViejos.stream()
                            .filter(h -> !c.getHechos().contains(h))
                            .collect(Collectors.toList());

                    this.hechosRepository.getHechosSinColeccion()
                            .forEach(h -> {
                                if (c.getFuentes().contains(h.getCargaOrigen())
                                        && c.cumpleTodosLosCriterios(h)
                                        && !c.estaEnColeccion(h.getId())) {
                                    h.agregarColeccion(c.getId());
                                    c.agregarHecho(h);
                                    this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
                                }
                            });
                    this.coleccionRepository.save(c);

                    this.actualizarHechosEliminados(hechosRemovidos, c.getId());

                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error refactorizando colecciones: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }

    private void asignarCriteriosPertenenciaDTO(Coleccion coleccion, CriterioPertenenciaInputDTO c) {
        if(!coleccion.getCriterios().isEmpty()) {
            coleccion.setCriterios(new ArrayList<>());
        }

        if(c.getCategoria() != null) {
            var categoria = this.categoriaRepository.getByName(c.getCategoria());
            if (categoria == null) {
                categoria = this.categoriaRepository.save(new Categoria(c.getCategoria()));
            }
            CriterioSegunCategoria criterio = new CriterioSegunCategoria(categoria);
            coleccion.agregarCriterio(criterio);
        }

        if(c.getPais() != null) {
            var pais = this.paisRepository.getByName(c.getPais());
            if (pais == null) {
                pais = this.paisRepository.save(new Pais(c.getPais()));
            }
            CriterioSegunLugar criterio = new CriterioSegunLugar(pais);
            coleccion.agregarCriterio(criterio);
        }

        if(c.getFecha() != null) {
            Date fechaInicio = ParseFecha.parseFecha(c.getFecha().getFechaInicio());
            Date fechaFin = ParseFecha.parseFecha(c.getFecha().getFechaFin());
            CriterioSegunFecha criterio = new CriterioSegunFecha(fechaInicio, fechaFin);
            coleccion.agregarCriterio(criterio);
        }
    }

    private void agregarHechos(Coleccion coleccion) {
        List<HechoAgregacion> hechos = this.hechosRepository.getAllHechos();
        List<HechoAgregacion> hechosColeccion = hechos.stream()
                .filter(h -> {
                    return coleccion.getFuentes().contains(h.getCargaOrigen());
                })
                .filter(coleccion::cumpleTodosLosCriterios)
                .peek(h -> {
                    h.agregarColeccion(coleccion.getId());
                    this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
                    coleccion.agregarHecho(h);
                })
                .toList();
    }

    private void actualizarHechosEliminados(List<HechoAgregacion> hechosRemovidos, String idColeccion) {
        hechosRemovidos.forEach(h -> {
            h.eliminarColeccion(idColeccion);
            this.hechosRepository.update(h, h.getId(), h.getCargaOrigen());
        });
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
