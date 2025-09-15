package agregacion.services.impl;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import agregacion.models.dto.input.ColeccionInputDTO;
import agregacion.models.dto.input.CriterioPertenenciaInputDTO;
import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.models.dto.input.UpdateColeccionInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import agregacion.models.dto.output.HechoAgregacionOutputDTO;
import agregacion.models.entities.*;
import agregacion.models.entities.Consenso.*;
import agregacion.models.entities.Criterios.CriterioSegunCategoria;
import agregacion.models.entities.Criterios.CriterioSegunFecha;
import agregacion.models.entities.Criterios.CriterioSegunLugar;
import agregacion.models.repositories.*;
import agregacion.services.IColeccionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import utils.ParseFecha;
import utils.StringToCargaOrigen;
import utils.StringToModoNavegacion;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class ColeccionService implements IColeccionService {
    private static final Logger logger = LoggerFactory.getLogger(ColeccionService.class);

    private IColeccionRepository coleccionRepository;
    private IAgregacionHechoRepository hechosRepository;
    private IACategoriaRepository categoriaRepository;
    private IAEtiquetaRepository etiquetaRepository;

    private IALugarRepository lugarRepository;
    private IALocalidadRepository localidadRepository;
    private IACiudadRepository ciudadRepository;
    private IAProvinciaRepository provinciaRepository;

    private Map<String, ConsensoBasico> estrategiasConsenso = Map.of(
            "MULTIPLESMENCIONES", new MultiplesMenciones(),
            "MAYORIASIMPLE", new MayoriaSimple(),
            "ABSOLUTA", new Absoluta()
    );

    public ColeccionService(IColeccionRepository coleccionRepository, IAgregacionHechoRepository hechosRepository, IACategoriaRepository categoriaRepository, IAEtiquetaRepository etiquetaRepository, IALugarRepository lugarRepository, IALocalidadRepository localidadRepository, IACiudadRepository ciudadRepository, IAProvinciaRepository provinciaRepository) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.etiquetaRepository = etiquetaRepository;
        this.lugarRepository = lugarRepository;
        this.localidadRepository = localidadRepository;
        this.ciudadRepository = ciudadRepository;
        this.provinciaRepository = provinciaRepository;
    }

    @Override
    public Mono<ColeccionOutputDTO> create(ColeccionInputDTO coleccionInputDTO) {
        var tituloExistente = this.coleccionRepository.findByTitulo(coleccionInputDTO.getTitulo());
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
    public Mono<ColeccionOutputDTO> getColeccionById(Long id) {
        Coleccion coleccion = this.coleccionRepository.findById(id).orElse(null);
        if (coleccion == null || coleccion.getEliminado()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }
        return Mono.just(ColeccionOutputDTO.toOutputDTO(coleccion));
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        Coleccion coleccion = this.coleccionRepository.findById(id).orElse(null);
        if(coleccion == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Coleccion no existente"
            );
        }
        this.coleccionRepository.deleteById(id);

        coleccion.getHechos().forEach(h -> {
            h.eliminarColeccion(coleccion.getId());
            this.hechosRepository.save(h);
        });

        return Mono.empty();
    }

    @Override
    public Mono<PageOutputDTO> getAllColecciones(PageInputDTO paginacion) {
//        List<ColeccionOutputDTO> colecciones = this.coleccionRepository
//                .getAllByPage(paginacion)
//                .stream()
//                .map(ColeccionOutputDTO::toOutputDTO)
//                .toList();
//
//        return Mono.just(new PageOutputDTO(
//                paginacion.getPage(),
//                paginacion.getLimit(),
//                this.coleccionRepository.countAll(),
//                new ArrayList<>(colecciones)
//        ));
        return Mono.empty();
    }

    @Override
    public Mono<ColeccionOutputDTO> update(Long id, UpdateColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.findById(id).orElse(null);
        if(coleccionExistente == null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }

        if(coleccion.getTitulo() != null) {
            var tituloExistente = this.coleccionRepository.findByTitulo(coleccion.getTitulo());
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
                            h.agregarColeccion(coleccionExistente);
                            coleccionExistente.agregarHecho(h);
                            this.hechosRepository.save(h);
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
                            h.agregarColeccion(coleccionExistente);
                            coleccionExistente.agregarHecho(h);
                            this.hechosRepository.save(h);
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
    public Mono<PageOutputDTO> getAllHechosColeccion(Long id, PageInputDTO paginacion, FiltroInputDTO filtroDTO) {
        Coleccion coleccion = this.coleccionRepository.findById(id).orElse(null);
        if(coleccion == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coleccion no existente"
            );
        }

        CategoriaA categoria = this.categoriaRepository.findByNombre(filtroDTO.getCategoria().orElse(null));
        Date fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().orElse(null));
        Date fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().orElse(null));
        LugarA lugarA = new LugarA();
        CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().orElse(null));
        ModoNavegacion modoNavegacion = StringToModoNavegacion.ParsearModoNavegacion(filtroDTO.getModoNavegacion().orElse(null));

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, lugarA, enumOrigen, modoNavegacion);

        List<HechoAgregacion> hechosFiltrados = this.getHechosFiltered(paginacion, coleccion.getHechosDisponibles(), filtro);
        List<HechoAgregacionOutputDTO> hechosOutputDTO = hechosFiltrados.stream()
                .map(HechoAgregacionOutputDTO::toOutputDTO)
                .toList();

//        return Mono.just(new PageOutputDTO(
//                paginacion.getPage(),
//                paginacion.getLimit(),
//                this.coleccionRepository.count(),
//                new ArrayList<>(hechosOutputDTO)
//        ));
        return Mono.empty();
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
        return Flux.fromIterable(this.coleccionRepository.findAll())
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
                                    h.agregarColeccion(c);
                                    c.agregarHecho(h);
                                    this.hechosRepository.save(h);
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
            CategoriaA categoria = this.categoriaRepository.findByNombre(c.getCategoria());
            if (categoria == null) {
                categoria = new CategoriaA();
                categoria.setNombre(c.getCategoria());
                this.categoriaRepository.save(categoria);
            }
            CriterioSegunCategoria criterio = new CriterioSegunCategoria();
            criterio.setCategoria(categoria.getNombre());
            coleccion.agregarCriterio(criterio);
        }


        // TODO: CORREGIR ESTO, NO DEBERIA SER getPais()
        if(c.getLugar() != null) {
            CriterioSegunLugar criterio = new CriterioSegunLugar();
            criterio.setLocalidad(c.getLugar().getLocalidad());
            criterio.setCiudad(c.getLugar().getCiudad());
            criterio.setProvincia(c.getLugar().getProvincia());

            coleccion.agregarCriterio(criterio);
        }

        if(c.getFecha() != null) {
            Date fechaInicio = ParseFecha.parseFecha(c.getFecha().getFechaInicio());
            Date fechaFin = ParseFecha.parseFecha(c.getFecha().getFechaFin());
            CriterioSegunFecha criterio = new CriterioSegunFecha();
            criterio.setFechaInicio(fechaInicio);
            criterio.setFechaFin(fechaFin);
            coleccion.agregarCriterio(criterio);
        }
    }

    private void agregarHechos(Coleccion coleccion) {
        List<HechoAgregacion> hechos = this.hechosRepository.findAll();
        List<HechoAgregacion> hechosColeccion = hechos.stream()
                .filter(h -> {
                    return coleccion.getFuentes().contains(h.getCargaOrigen());
                })
                .filter(coleccion::cumpleTodosLosCriterios)
                .peek(h -> {
                    h.agregarColeccion(coleccion);
                    this.hechosRepository.save(h);
                    coleccion.agregarHecho(h);
                })
                .toList();
    }

    private void actualizarHechosEliminados(List<HechoAgregacion> hechosRemovidos, String idColeccion) {
        hechosRemovidos.forEach(h -> {
            h.eliminarColeccion(idColeccion);
            this.hechosRepository.save(h);
        });
    }

    // Para tests
    @Override
    public Mono<PageOutputDTO> getHechosTotales(PageInputDTO paginacion) {
//        var data = this.hechosRepository.getAllByPage(paginacion, null);
//        PageOutputDTO pag = new PageOutputDTO(
//                paginacion.getPage(),
//                paginacion.getLimit(),
//                this.hechosRepository.countAll(),
//                new ArrayList<>(data)
//        );
//
//        return Mono.just(pag);
        return Mono.empty();
    }
}
