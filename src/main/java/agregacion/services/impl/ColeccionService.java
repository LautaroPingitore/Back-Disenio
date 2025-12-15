package agregacion.services.impl;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import agregacion.models.dto.input.*;
import agregacion.models.dto.output.ColeccionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.entities.*;
import agregacion.models.entities.Consenso.*;
import agregacion.models.entities.Criterios.CriterioDePertenencia;
import agregacion.models.entities.Criterios.CriterioSegunCategoria;
import agregacion.models.entities.Criterios.CriterioSegunFecha;
import agregacion.models.entities.Criterios.CriterioSegunLugar;
import agregacion.models.repositories.*;
import agregacion.services.IColeccionService;
import agregacion.services.INormalizadorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import utils.ParseFecha;
import utils.StringToCargaOrigen;

import java.util.ArrayList;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class ColeccionService implements IColeccionService {
    private static final Logger logger = LoggerFactory.getLogger(ColeccionService.class);

    private IColeccionRepository coleccionRepository;
    private IAgregacionHechoRepository hechosRepository;
    private INormalizadorService normalizadorService;
    private IConsensoRepository consensoRepository;

    @Value("${metadata.fuentes}")
    private Integer cantFuentes;

    private Map<String, Long> estrategiasConsenso = Map.of(
            "BASICO", 1L,
            "MULTIPLESMENCIONES", 2L,
            "MAYORIASIMPLE", 3L,
            "ABSOLUTA", 4L
    );

    private Map<Long, ConsensoBasico> consensosNuevos = Map.of(
            1L, new Basico(),
            2L, new MultiplesMenciones(),
            3L, new MayoriaSimple(),
            4L, new Absoluta()
    );

    public ColeccionService(
            IColeccionRepository coleccionRepository,
            IAgregacionHechoRepository hechosRepository,
            INormalizadorService normalizadorService,
            IConsensoRepository consensoRepository
    ) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.normalizadorService = normalizadorService;
        this.consensoRepository = consensoRepository;
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public ColeccionOutputDTO create(ColeccionInputDTO coleccionInputDTO) {
        var tituloExistente = this.coleccionRepository.findByTitulo(coleccionInputDTO.getTitulo());
        if(tituloExistente != null) {
            throw new ConflictException("Titulo existente");
        }

        var fuentes = new ArrayList<CargaOrigen>();
        coleccionInputDTO.getFuentes().forEach(f -> {
            CargaOrigen fuente = StringToCargaOrigen.ParsearCargaOrigen(f.toUpperCase().replaceAll(" ", ""));
            if (fuente == null) {
                throw new BadRequestException("Fuente no valida (Valores validos: Dinamica, Estatica, Proxy)");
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
            Long idConsenso = this.estrategiasConsenso.get(estartegia);
            if(idConsenso == null) {
                throw new BadRequestException("Metodo de consenso no valido (Valores validos: Basico, Multiples Menciones, Mayoria Simple, Absoluta)");
            }
            ConsensoBasico consenso = this.consensoRepository.findById(idConsenso).orElse(null);
            if(consenso == null) {
                consenso = this.consensosNuevos.get(idConsenso);
                consenso.setCantFuentes(this.cantFuentes);
                consenso.setId(idConsenso);
                consenso = this.consensoRepository.save(consenso);
            }

            coleccion.setMetodoConsenso(consenso);
        } else {
            Long idConsenso = this.estrategiasConsenso.get("BASICO");
            ConsensoBasico consenso = this.consensoRepository.findById(idConsenso).orElse(null);
            if(consenso == null) {
                consenso = this.consensosNuevos.get(idConsenso);
                consenso.setId(idConsenso);
                consenso = this.consensoRepository.save(consenso);
            }

            coleccion.setMetodoConsenso(consenso);
        }

        this.asignarCriteriosPertenenciaDTO(coleccion, coleccionInputDTO.getCriterios());

        Coleccion guardada = this.coleccionRepository.save(coleccion);

        this.agregarHechos(guardada);

        Coleccion coleccionFinal = this.coleccionRepository.save(guardada);

        return ColeccionOutputDTO.toOutputDTO(coleccionFinal);
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public ColeccionOutputDTO getColeccionById(String id) {
        Coleccion coleccion = this.coleccionRepository.findById(id);
        if (coleccion == null || coleccion.getEliminado()) {
            throw new NotFoundException("Coleccion no existente");
        }
        return ColeccionOutputDTO.toOutputDTO(coleccion);
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public void deleteById(String id) {
        Coleccion coleccion = this.coleccionRepository.findById(id);
        if(coleccion == null) {
            throw new NotFoundException("Coleccion no existente");
        }
        coleccion.getHechos().forEach(h -> {
            h.eliminarColeccion(coleccion.getId());
            this.hechosRepository.save(h);
        });

        this.coleccionRepository.deleteById(id);
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public PageOutputDTO getAllColecciones(Pageable paginacion) {
        var colecciones = this.coleccionRepository.findAllByEliminadoIsFalse(paginacion);
        var coleccionesDTO = colecciones.stream()
                .map(ColeccionOutputDTO::toOutputDTO)
                .toList();

        return new PageOutputDTO(
                colecciones.getTotalPages(),
                colecciones.getTotalElements(),
                paginacion.getPageNumber(),
                new ArrayList<>(coleccionesDTO)
        );
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public PageOutputDTO getColeccionesDestacadas(Pageable paginacion) {
        var colecciones = this.coleccionRepository.findAllByEliminadoIsFalseAndHechosIsNotEmptyOrderByFechaCargaDesc(paginacion);
        var coleccionesDTO = colecciones.stream()
                .map(ColeccionOutputDTO::toOutputDTO)
                .toList();

        return new PageOutputDTO(
                colecciones.getTotalPages(),
                colecciones.getTotalElements(),
                paginacion.getPageNumber(),
                new ArrayList<>(coleccionesDTO)
        );
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public ColeccionOutputDTO update(String id, UpdateColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.findById(id);
        if (coleccionExistente == null) {
            throw new NotFoundException("Coleccion no existente");
        }

        // 1. Validar Título
        if (coleccion.getTitulo() != null) {
            var tituloExistente = this.coleccionRepository.findByTitulo(coleccion.getTitulo());
            if (tituloExistente != null && !tituloExistente.getId().equals(id)) { // Importante: chequear que no sea la misma colección
                throw new ConflictException("Titulo existente");
            }
            coleccionExistente.setTitulo(coleccion.getTitulo());
        }

        // 2. Actualizar Descripción
        if (coleccion.getDescripcion() != null) {
            coleccionExistente.setDescripcion(coleccion.getDescripcion());
        }

        // Flag para saber si tenemos que recalcular los hechos
        boolean requiereRecalculo = false;

        // 3. Actualizar Criterios
        if (coleccion.getCriterios() != null) {
            this.asignarCriteriosPertenenciaDTO(coleccionExistente, coleccion.getCriterios());
            requiereRecalculo = true;
        }

        // 4. Actualizar Fuentes
        if (coleccion.getFuentes() != null && !coleccion.getFuentes().isEmpty()) {
            var nuevasFuentes = new ArrayList<CargaOrigen>();
            coleccion.getFuentes().forEach(f -> {
                CargaOrigen fuente = StringToCargaOrigen.ParsearCargaOrigen(f.toUpperCase().replaceAll(" ", ""));
                if (fuente == null) {
                    throw new BadRequestException("Fuente no valida (Valores validos: Dinamica, Estatica, Proxy)");
                }
                nuevasFuentes.add(fuente);
            });
            // Usamos clear y addAll por seguridad, aunque setFuentes suele fallar menos si no es Entity
            coleccionExistente.getFuentes().clear();
            coleccionExistente.getFuentes().addAll(nuevasFuentes);
            requiereRecalculo = true;
        }

        // 5. Actualizar Consenso
        if (coleccion.getMetodoConsenso() != null) {
            var estrategia = coleccion.getMetodoConsenso().toUpperCase().replaceAll(" ", "");
            Long metodoId = this.estrategiasConsenso.get(estrategia);
            if (metodoId == null) {
                throw new BadRequestException("Metodo de consenso no valido");
            }
            ConsensoBasico consenso = this.consensoRepository.findById(metodoId).orElse(null);
            if (consenso == null) {
                consenso = this.consensosNuevos.get(metodoId);
                if(metodoId != 1L) consenso.setCantFuentes(this.cantFuentes);
                consenso.setId(metodoId);
                consenso = this.consensoRepository.save(consenso);
            }

            coleccionExistente.setMetodoConsenso(consenso);
        }

        // 6. LÓGICA CENTRALIZADA DE RECALCULO (Se ejecuta una sola vez)
        if (requiereRecalculo) {
            // A. Guardamos copia de los hechos actuales ANTES de refactorizar
            var hechosAntesDeRefactorizar = new ArrayList<>(coleccionExistente.getHechos());

            coleccionExistente.refactorizarHechosQueCumplenCriterios();

            var hechosDespuesDeRefactorizar = coleccionExistente.getHechos(); // Lista viva
            var hechosEliminados = hechosAntesDeRefactorizar.stream()
                    .filter(h -> !hechosDespuesDeRefactorizar.contains(h))
                    .toList();

            this.hechosRepository.getHechosSinColeccion().forEach(h -> {
                if (coleccionExistente.getFuentes().contains(h.getCargaOrigen())
                        && coleccionExistente.cumpleTodosLosCriterios(h)
                        && !coleccionExistente.estaEnColeccion(h.getId())) {

                    h.agregarColeccion(coleccionExistente);
                    coleccionExistente.agregarHecho(h);
                    this.hechosRepository.save(h);
                }
            });

            this.coleccionRepository.save(coleccionExistente);

            if (!hechosEliminados.isEmpty()) {
                this.actualizarHechosEliminados(hechosEliminados, coleccionExistente.getId());
            }

            this.agregarHechos(coleccionExistente);
        } else {
            this.coleccionRepository.save(coleccionExistente);
        }

        return ColeccionOutputDTO.toOutputDTO(coleccionExistente);
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public Mono<Void> refactorizarHechosColeccion() {
        return Mono.fromCallable(() -> this.coleccionRepository.findAll())
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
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
        // CORRECCIÓN CRÍTICA: No usar setCriterios(new ArrayList). Usar clear().
        if (coleccion.getCriterios() != null) {
            coleccion.getCriterios().clear();
        }

        List<CriterioDePertenencia> nuevosCriterios = new ArrayList<>();

        if (c.getCategoria() != null) {
            String nombreCat = this.normalizadorService.normalizar(c.getCategoria());
            CriterioSegunCategoria criterio = new CriterioSegunCategoria();
            criterio.setCategoria(nombreCat);
            nuevosCriterios.add(criterio);
        }

        if (c.getLugar() != null) {
            CriterioSegunLugar criterio = new CriterioSegunLugar();
            criterio.setLocalidad(c.getLugar().getLocalidad());
            criterio.setCiudad(c.getLugar().getCiudad());
            criterio.setProvincia(c.getLugar().getProvincia());
            nuevosCriterios.add(criterio);
        }

        if (c.getFecha() != null) {
            Date fechaInicio = ParseFecha.parseFecha(c.getFecha().getFechaInicio());
            Date fechaFin;
            if(c.getFecha().getFechaFin() == null) {
                fechaFin = new Date(System.currentTimeMillis());
            } else {
                fechaFin = ParseFecha.parseFecha(c.getFecha().getFechaFin());
            }
            CriterioSegunFecha criterio = new CriterioSegunFecha();
            criterio.setFechaInicio(fechaInicio);
            criterio.setFechaFin(fechaFin);
            nuevosCriterios.add(criterio);
        }

        coleccion.getCriterios().addAll(nuevosCriterios);
    }

    private void agregarHechos(Coleccion coleccion) {
        List<HechoAgregacion> hechos = this.hechosRepository.findAllByEstaDisponibleIsTrue();

        hechos.stream()
                .filter(h -> {
                    return coleccion.getFuentes().contains(h.getCargaOrigen());
                })
                .filter(coleccion::cumpleTodosLosCriterios)
                .forEach(h -> {
                    h.agregarColeccion(coleccion);
                    coleccion.agregarHecho(h);
                });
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
