package agregacion.services.impl;

import _exceptions.NotFoundException;
import agregacion.models.dto.NominatimAddressResponseDTO;
import agregacion.models.dto.NominatimResponseDTO;
import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;
import agregacion.models.dto.output.HechoAgregacionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.entities.*;
import agregacion.models.entities.Consenso.Absoluta;
import agregacion.models.entities.Consenso.ConsensoBasico;
import agregacion.models.entities.Consenso.MayoriaSimple;
import agregacion.models.entities.Consenso.MultiplesMenciones;
import agregacion.models.entities.Filtro.HechoSpecifications;
import agregacion.models.repositories.IAEtiquetaRepository;
import agregacion.models.repositories.IALugarRepository;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.IColeccionRepository;
import agregacion.services.IHechoService;
import agregacion.services.INormalizadorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;
import utils.ParseFecha;
import utils.StringToCargaOrigen;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

@Service
public class HechoService implements IHechoService {
    private Logger logger = Logger.getLogger(HechoService.class.getName());

    @Value("${metadata.fuentes}")
    protected Integer cantFuentes;

    private List<ConsensoBasico> consensos = List.of(
            new Absoluta(),
            new MayoriaSimple(),
            new MultiplesMenciones()
    );
    private WebClient nominatimWebClient;

    private IAgregacionHechoRepository hechoRepository;
    private INormalizadorService normalizadorService;
    private IALugarRepository lugarRepository;
    private IColeccionRepository coleccionRepository;
    private IAEtiquetaRepository etiquetaRepository;

    public HechoService(IAgregacionHechoRepository hechoRepository,
                        INormalizadorService normalizadorService,
                        IALugarRepository lugarRepository,
                        IColeccionRepository coleccionRepository,
                        IAEtiquetaRepository etiquetaRepository,
                        WebClient.Builder webClientBuilder
    ) {
        this.hechoRepository = hechoRepository;
        this.normalizadorService = normalizadorService;
        this.lugarRepository = lugarRepository;
        this.coleccionRepository = coleccionRepository;
        this.etiquetaRepository = etiquetaRepository;

        this.nominatimWebClient = webClientBuilder
                .baseUrl("https://nominatim.openstreetmap.org")
                .defaultHeader(HttpHeaders.USER_AGENT, "MiAppDeAgregacion/1.0")
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public HechoAgregacionOutputDTO getHechoById(Long id) {
        HechoAgregacion hecho = this.hechoRepository.findById(id).orElse(null);
        if(hecho == null || !hecho.getEstaDisponible()) {
            throw new NotFoundException("Hecho no existente");
        }
        return HechoAgregacionOutputDTO.toOutputDTO(hecho);
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public PageOutputDTO getHechos(Pageable paginacion, FiltroInputDTO filtroDTO) {
        Specification<HechoAgregacion> spec = Specification.where(null);
        spec = spec.and(HechoSpecifications.esteDisponible());

        if(filtroDTO.getCategoria().isPresent()) {
            spec = spec.and(HechoSpecifications.conCategoria(filtroDTO.getCategoria().get()));
        }
        if(filtroDTO.getFechaInicio().isPresent()) {
            Date fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().get());
            spec = spec.and(HechoSpecifications.conFechaDesde(fechaI));
        }
        if(filtroDTO.getFechaFin().isPresent()) {
            Date fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().get());
            spec = spec.and(HechoSpecifications.conFechaHasta(fechaF));
        }
        if(filtroDTO.getLocalidad().isPresent()) {
            spec = spec.and(HechoSpecifications.conLocalidad(filtroDTO.getLocalidad().get()));
        }
        if(filtroDTO.getCiudad().isPresent()) {
            spec = spec.and(HechoSpecifications.conCiudad(filtroDTO.getCiudad().get()));
        }
        if(filtroDTO.getProvincia().isPresent()) {
            spec = spec.and(HechoSpecifications.conProvincia(filtroDTO.getProvincia().get()));
        }
        if(filtroDTO.getCargaOrigen().isPresent()) {
            CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().get());
            spec = spec.and(HechoSpecifications.conCargaOrigen(enumOrigen));
        }
        if(filtroDTO.getMisHechos().isPresent()) {
            spec = spec.and(HechoSpecifications.creadaPor(filtroDTO.getMisHechos().get()));
        }

        Page<HechoAgregacion> hechosFiltrados;
        if(filtroDTO.getIdColeccion().isPresent()) {
            Coleccion c = this.coleccionRepository.findByIdAndEliminadoIsFalse(filtroDTO.getIdColeccion().get());
            if(c == null) {
                throw new NotFoundException("Coleccion no existente");
            }
            spec = spec.and(HechoSpecifications.perteneceAColeccion(c.getId()));

            if (filtroDTO.getBusquedaCurada() && !c.getMetodoConsenso().getString().equals("basico")) {
                String nombreConsenso = c.getMetodoConsenso().getString();
                spec = spec.and(HechoSpecifications.esCurado(nombreConsenso));
            }
        }
        hechosFiltrados = this.hechoRepository.findAll(spec, paginacion);

        return new PageOutputDTO(
                hechosFiltrados.getTotalPages(),
                hechosFiltrados.getTotalElements(),
                paginacion.getPageNumber(),
                hechosFiltrados.getContent().stream().map(HechoAgregacionOutputDTO::toOutputDTO).toList()
        );
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public PageOutputDTO getHechosDestacados(Pageable paginacion) {
        Page<HechoAgregacion> hechosDestacados = this.hechoRepository.findAllByEstaDisponibleIsTrueAndMultimediaNotEmptyOrderByFechaAcontecimientoDesc(paginacion);

        return new PageOutputDTO(
                hechosDestacados.getTotalPages(),
                hechosDestacados.getTotalElements(),
                paginacion.getPageNumber(),
                hechosDestacados.getContent().stream().map(HechoAgregacionOutputDTO::toOutputDTO).toList()
        );
    }

    @Override
    public void crearHechoDinamica(HechoDinamicaInputDTO hecho) {
        HechoAgregacion agregacion = this.hechoRepository.findByIdFuenteAndCargaOrigen(hecho.getId(), CargaOrigen.DINAMICA);
        if(agregacion != null) {
            if(hecho.getNuevo()) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "El hecho ya existe en la base de datos"
                );
            }

            boolean necesitaVerificacionColecciones = false;

            if (hecho.getTitulo() != null) {
                agregacion.setTitulo(hecho.getTitulo());
            }
            if (hecho.getDescripcion() != null) {
                agregacion.setDescripcion(hecho.getDescripcion());
            }
            if (hecho.getFechaAcontecimiento() != null) {
                agregacion.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
                necesitaVerificacionColecciones = true;
            }

            if (hecho.getCategoria() != null) {
                String nombreCatNormalizado = this.normalizadorService.normalizar(hecho.getCategoria());
                agregacion.setCategoria(nombreCatNormalizado);
                necesitaVerificacionColecciones = true;
            }
            if (hecho.getLugar() != null) {
                LugarA lug = LugarA.fromDTO(hecho.getLugar());
                this.lugarRepository.save(lug);
                agregacion.setLugar(lug);
                necesitaVerificacionColecciones = true;
            }

            if (hecho.getMultimedia() != null) {
                List<MultimediaA> nuevasMult = hecho.getMultimedia().stream()
                        .map(MultimediaA::fromDTO)
                        .toList();
                agregacion.setMultimedia(new ArrayList<>(nuevasMult));
            }

            agregacion.setFechaActualizacion(hecho.getFechaCarga() != null ? hecho.getFechaCarga() : Date.valueOf(java.time.LocalDate.now()));
            if(necesitaVerificacionColecciones) {
                this.verificacionColecciones(agregacion);
            }

        } else {
            if(!hecho.getNuevo()) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El hecho no existe en la base de datos"
                );
            }

            String nombreCatNormalizado = this.normalizadorService.normalizar(hecho.getCategoria());

            LugarA lug = LugarA.fromDTO(hecho.getLugar());
            this.lugarRepository.save(lug);

            List<MultimediaA> mult = List.of();
            if(hecho.getMultimedia() != null && !hecho.getMultimedia().isEmpty()) {
                mult = hecho.getMultimedia().stream().map(MultimediaA::fromDTO).toList();
            }

            agregacion = new HechoAgregacion.Builder(
                    hecho.getId(),
                    hecho.getTitulo(),
                    hecho.getDescripcion(),
                    nombreCatNormalizado,
                    lug,
                    hecho.getFechaAcontecimiento(),
                    hecho.getFechaCarga(),
                    CargaOrigen.DINAMICA
            )
                    .multimedia(mult)
                    .fechaActualizacion(hecho.getFechaCarga())
                    .idUsuario(hecho.getIdUsuario())
                    .build();

            agregacion.setIdUsuario(hecho.getIdUsuario() != null ? hecho.getIdUsuario() : null);
            agregacion.setAnonimo(hecho.getAnonimo() != null ? hecho.getAnonimo() : true);
        }

        this.hechoRepository.save(agregacion);
    }

    private void verificacionColecciones(HechoAgregacion h) {
        List<Coleccion> coleccionesActuales = new ArrayList<>(h.getColeccionesEnLasQueEsta());

        coleccionesActuales.forEach(c -> {
            if(!c.cumpleTodosLosCriterios(h)) {
                c.sacarDeColeccion(h.getId());
                h.eliminarColeccion(c.getId());
                this.coleccionRepository.save(c);
            }
        });
    }

    @Override
    public void crearHechosEstatica(List<HechoEstaticaInputDTO> hechos) {
        AtomicReference<Integer> errores = new AtomicReference<>(0);

        hechos.forEach(h -> {
            HechoAgregacion agregacion = this.hechoRepository.findByTituloAndCargaOrigen(h.getTitulo(), CargaOrigen.ESTATICA);
            if(agregacion != null) {
                errores.updateAndGet(v -> v + 1);
            } else {
                String nombreCat = this.normalizadorService.normalizar(h.getCategoria());

                LugarA lug = this.lugarRepository.findByLatitudAndLongitud(h.getLugar().getLatitud(),  h.getLugar().getLongitud());
                if(lug == null) {
                    lug = this.lugarRepository.save(LugarA.fromDTO(h.getLugar()));
                }

                Long ultimoIdFuente = this.hechoRepository.findMaxIdFuenteByCargaOrigen(CargaOrigen.ESTATICA);

                agregacion = new HechoAgregacion.Builder(
                        (ultimoIdFuente != null ? ultimoIdFuente + 1 : 1),
                        h.getTitulo(),
                        h.getDescripcion(),
                        nombreCat,
                        lug,
                        h.getFechaAcontecimiento(),
                        h.getFechaCarga(),
                        CargaOrigen.ESTATICA
                )
                        .fechaActualizacion(h.getFechaCarga())
                        .build();

                this.hechoRepository.save(agregacion);
            }
        });

        logger.warning("No se pudieron importar " + errores + " hechos por conflicto de IDs");
    }

    @Override
    public void crearHechosProxy(List<HechoProxyInputDTO> hechos) {
        AtomicReference<Integer> actualizaciones = new AtomicReference<>(0);
        hechos.forEach(h -> {
            HechoAgregacion agregacion = this.hechoRepository.findByIdFuenteAndCargaOrigen(h.getId(), CargaOrigen.PROXY);
            if(agregacion != null) {
                actualizaciones.updateAndGet(a -> a + 1);
            } else {
                String nombreCat = this.normalizadorService.normalizar(h.getCategoria());

                LugarA lug = this.lugarRepository.findByLatitudAndLongitud(h.getLatitud(),  h.getLongitud());
                if(lug == null) {
                    lug = this.obtenerLugarDesdeAPI(h.getLatitud(), h.getLongitud());
                    this.lugarRepository.save(lug);
                }

                agregacion = new HechoAgregacion.Builder(
                        h.getId(),
                        h.getTitulo(),
                        h.getDescripcion(),
                        nombreCat,
                        lug,
                        h.getFecha_hecho(),
                        h.getCreated_at(),
                        CargaOrigen.PROXY
                )
                        .fechaActualizacion(h.getUpdated_at())
                        .build();

            }

            this.hechoRepository.save(agregacion);
            logger.info("Se han actualizado " + actualizaciones + " hechos existentes");
        });
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public Mono<Void> consensuarHechos() {
        List<HechoAgregacion> hechos = this.hechoRepository.findAll();
        this.consensos.forEach(c -> {
            System.out.println("Iniciando consenso: " + c.getString());
            var mapaConsenso = c.consensuarHechos(hechos, this.cantFuentes);

            var etiqueta = this.etiquetaRepository.findByNombre(c.getString());
            if(etiqueta == null) {
                etiqueta = new EtiquetaA();
                etiqueta.setNombre(c.getString());
                etiqueta = this.etiquetaRepository.save(etiqueta);
            }

            var consensuados = mapaConsenso.get("Consensuados");
            var fallidos = mapaConsenso.get("Fallidos");

            EtiquetaA finalEtiqueta = etiqueta;
            consensuados.forEach(hc -> {
                if(hc.agregarEtiqueta(finalEtiqueta)) this.hechoRepository.save(hc);
            });

            fallidos.forEach(hf -> {
                if(hf.eliminarEtiqueta(finalEtiqueta)) this.hechoRepository.save(hf);
            });
        });

        return Mono.empty();
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public List<HechoAgregacionOutputDTO> getAll() {
        var h = this.hechoRepository.findAll();
        return h.stream().map(HechoAgregacionOutputDTO::toOutputDTO).toList();
    }

    private LugarA obtenerLugarDesdeAPI(Double latitud, Double longitud) {
        try {
            NominatimResponseDTO response = this.nominatimWebClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/reverse")
                            .queryParam("format", "jsonv2")
                            .queryParam("lat", latitud)
                            .queryParam("lon", longitud)
                            .queryParam("accept-language", "es-ES")
                            .build()
                    )
                    .header(HttpHeaders.USER_AGENT, "MiAppDeAgregacion/1.0")
                    .retrieve()
                    .bodyToMono(NominatimResponseDTO.class)
                    .block();

            LugarA nuevoLugar = new LugarA();
            nuevoLugar.setLatitud(latitud);
            nuevoLugar.setLongitud(longitud);

            if (response != null || response.getAddress() != null) {
                nuevoLugar.setProvincia(response.getAddress().getState());
                nuevoLugar.setCiudad(response.getAddress().getCity());
                nuevoLugar.setLocalidad(response.getAddress().getSuburb());
            }

            nuevoLugar.curarLugar();

            return nuevoLugar;
        } catch (Exception e) {
            logger.warning("Error al llamar a la API de Geocodificación: " + e.getMessage());
            LugarA lugarFallido = new LugarA();
            lugarFallido.setCiudad("Desconocida");
            return lugarFallido;
        }
    }

    // Para tests
    @Override
    public Boolean hayProxys() {
        HechoAgregacion proxy = this.hechoRepository.findFirstByCargaOrigen(CargaOrigen.PROXY);
        return proxy != null;
    }

    @Override
    public Boolean hayEstaticas() {
        HechoAgregacion estatica = this.hechoRepository.findFirstByCargaOrigen(CargaOrigen.ESTATICA);
        return estatica != null;
    }
}
