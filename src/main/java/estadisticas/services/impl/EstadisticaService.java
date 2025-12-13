package estadisticas.services.impl;

import _exceptions.InternalException;
import estadisticas.models.dto.api.hechos.HechoAgregacionResponse;
import estadisticas.models.dto.api.spam.SpamResponse;
import estadisticas.models.dto.output.*;
import estadisticas.models.entities.*;
import estadisticas.models.repositories.*;
import estadisticas.services.IDatosService;
import estadisticas.services.IEstadisticaService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class EstadisticaService implements IEstadisticaService, IDatosService {
    private ICantSpamRepository cantSpamRepository;
    private ICategoriaConMasHechosRepository categoriaConMasHechosRepository;
    private IDiaHechosSegunCategoriaRepository diaHechosSegunCategoria;
    private IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion;
    private IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria;

    public EstadisticaService(ICantSpamRepository cantSpamRepository,
                              ICategoriaConMasHechosRepository categoriaConMasHechosRepository,
                              IDiaHechosSegunCategoriaRepository diaHechosSegunCategoria,
                              IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion,
                              IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria
    ) {
        this.cantSpamRepository = cantSpamRepository;
        this.categoriaConMasHechosRepository = categoriaConMasHechosRepository;
        this.diaHechosSegunCategoria = diaHechosSegunCategoria;
        this.provinciaConMasHechosEnColeccion = provinciaConMasHechosEnColeccion;
        this.provinciaConMasHechosConCategoria = provinciaConMasHechosConCategoria;
    }

    @Override
    @Transactional("estadisticasTransactionManager")
    public Boolean generarEstadisticasHechos(List<HechoAgregacionResponse> hechos) {
        return this.categoriaConMasHechos(hechos)
                && this.diaHechosSegunCategoria(hechos)
                && this.provinciaConMasHechosColeccion(hechos)
                && this.provinciaConMasHechosConCategoria(hechos);
    }

    @Override
    @Transactional("estadisticasTransactionManager")
    public Boolean generarEstadisticasSpam(SpamResponse spam) {
        CantSpam cs = new CantSpam();
        cs.setCantNoSpam(spam.getNoSpam());
        cs.setCantSpam(spam.getNoSpam());
        this.cantSpamRepository.save(cs);
        return true;
    }

    @Override
    public Date ultimaEjecucionEstadisticas() {
        if(this.cantSpamRepository.count() == 0) {
            return null;
        }

        return this.cantSpamRepository.findTopByOrderByFechaCalculoDesc()
                .getFechaCalculo();
    }

    private Boolean provinciaConMasHechosColeccion(List<HechoAgregacionResponse> hechos) {
        Map<String, Map<String, AtomicInteger>> mapaColecciones = new HashMap<>();

        hechos.forEach(h -> {
            var l = h.getLugar();

            if(h.getColeccionesEnLasQueEsta() != null && !h.getColeccionesEnLasQueEsta().isEmpty()) {
                h.getColeccionesEnLasQueEsta().forEach(c -> {
                    mapaColecciones
                            .computeIfAbsent(c, k -> new HashMap<>())
                            .merge(l.getProvincia(), new AtomicInteger(1), (oldVal, newVal) -> {
                                oldVal.addAndGet(1);
                                return oldVal;
                            });
                });
            }
        });

        AtomicBoolean error = new AtomicBoolean(false);
        mapaColecciones.forEach((id, provincia) -> {
            Map.Entry<String, AtomicInteger> maxProvincia = provincia.entrySet()
                    .stream()
                    .max(Comparator.comparingInt(e -> e.getValue().get()))
                    .orElse(null);

            if(maxProvincia != null) {
                ProvinciaConMasHechosEnColeccion entity = new ProvinciaConMasHechosEnColeccion();
                entity.setIdColeccion(id);
                entity.setProvincia(maxProvincia.getKey());
                entity.setCantidad(maxProvincia.getValue().get());

                this.provinciaConMasHechosEnColeccion.save(entity);
            } else {
                error.set(true);
            }
        });

        return !error.get();
    }

    private Boolean categoriaConMasHechos(List<HechoAgregacionResponse> hechos) {
        Map<String, AtomicInteger> mapaCantidad = new HashMap<>();

        hechos.forEach(h -> {
            mapaCantidad.merge(h.getCategoria(), new AtomicInteger(1), (oldVal, newVal) -> {
                oldVal.addAndGet(1);
                return oldVal;
            });
        });

        Map.Entry<String, AtomicInteger> maxCategoria = mapaCantidad.entrySet()
                .stream()
                .max(Comparator.comparingInt(e -> e.getValue().get()))
                .orElse(null);

        if(maxCategoria.getKey() != null) {
            CategoriaConMasHechos entity = new CategoriaConMasHechos();
            entity.setCategoria(maxCategoria.getKey());
            entity.setCantidad(maxCategoria.getValue().get());
            this.categoriaConMasHechosRepository.save(entity);

            return true;
        } else {
            return false;
        }
    }

    private Boolean provinciaConMasHechosConCategoria(List<HechoAgregacionResponse> hechos) {
        Map<String, Map<String, AtomicInteger>> mapaCategorias = new HashMap<>();

        hechos.forEach(h -> {
            var prov = h.getLugar().getProvincia();
            mapaCategorias
                    .computeIfAbsent(h.getCategoria(), k -> new HashMap<>())
                    .merge(prov, new AtomicInteger(1), (oldVal, newVal) -> {
                        oldVal.addAndGet(1);
                        return oldVal;
                    });
        });

        AtomicBoolean error = new AtomicBoolean(false);
        mapaCategorias.forEach((categoria, provincia) -> {
            Map.Entry<String, AtomicInteger> maxProvincia = provincia.entrySet()
                    .stream()
                    .max(Comparator.comparingInt(e -> e.getValue().get()))
                    .orElse(null);

            if(maxProvincia != null) {
                ProvinciaConMasHechosConCategoria entity = new ProvinciaConMasHechosConCategoria();
                entity.setCategoria(categoria);

                entity.setProvincia(maxProvincia.getKey());
                entity.setCantidad(maxProvincia.getValue().get());

                this.provinciaConMasHechosConCategoria.save(entity);
            } else {
                error.set(true);
            }
        });

        return !error.get();
    }

    private Boolean diaHechosSegunCategoria(List<HechoAgregacionResponse> hechos) {
        Map<String, Map<Integer, Integer>> resultado = new HashMap<>();

        hechos.forEach(h -> {
           Calendar cal = Calendar.getInstance();
           cal.setTime(h.getFechaAcontecimiento());
           int dia = cal.get(Calendar.DAY_OF_MONTH);

              resultado
                     .computeIfAbsent(h.getCategoria(), k -> new HashMap<>())
                     .merge(dia, 1, Integer::sum);
        });

        AtomicBoolean error = new AtomicBoolean(false);
        resultado.forEach((categoria, dias) -> {
            Map.Entry<Integer, Integer> maxDia = dias.entrySet()
                    .stream()
                    .max(Map.Entry.comparingByValue())
                    .orElse(null);

            if(maxDia != null) {
                DiaHechosSegunCategoria entity = new DiaHechosSegunCategoria();
                entity.setCategoria(categoria);

                entity.setDia(maxDia.getKey());
                entity.setCantidad(maxDia.getValue());

                this.diaHechosSegunCategoria.save(entity);
            } else {
                error.set(true);
            }
        });

        return !error.get();
    }

    @Override
    public CategoriaConMasHechosDTO getCategoriaConMasHechos() {
        var categoria = this.categoriaConMasHechosRepository.findTopByOrderByFechaCalculoDesc();
        if(categoria == null) {
            throw new InternalException("No se encontraron estadisticas de categoria con mas hechos");
        }
        return CategoriaConMasHechosDTO.from(categoria);
    }

    @Override
    public List<ProvinciaConMasHechosConCategoriaDTO> getProvinciaMasHechosDeCategoria() {
        Date ultimaFecha = this.provinciaConMasHechosConCategoria.ultimaFecha();
        var list = this.provinciaConMasHechosConCategoria.findAllByFechaCalculo(ultimaFecha);
        if(list == null || list.isEmpty()) {
            throw new InternalException("No se encontraron estadisticas de provincia con mas hechos con categoria");
        }
        return list.stream().map(ProvinciaConMasHechosConCategoriaDTO::from).toList();
    }

    @Override
    public List<ProvinciaConMasHechosDeColeccionDTO> getProvinciaMasHechosDeColeccion() {
        Date ultimaFecha = this.provinciaConMasHechosEnColeccion.ultimaFecha();
        var list = this.provinciaConMasHechosEnColeccion.findByFechaCalculo(ultimaFecha);
        if(list == null || list.isEmpty()) {
            throw new InternalException("No se encontraron estadisticas de provincia con mas hechos en coleccion");
        }
        return list.stream().map(ProvinciaConMasHechosDeColeccionDTO::from).toList();
    }

    @Override
    public List<DiaHechosSegunCategoriaDTO> getDiaHechosSegunCategoria() {
        Date ultimaFecha = this.provinciaConMasHechosConCategoria.ultimaFecha();
        var list = this.diaHechosSegunCategoria.findAllByFechaCalculo(ultimaFecha);
        if(list == null || list.isEmpty()) {
            throw new InternalException("No se encontraron estadisticas de dia con mas hechos segun categoria");
        }
        return list.stream().map(DiaHechosSegunCategoriaDTO::from).toList();
    }

    @Override
    public SpamDTO getSpam() {
        var spam = this.cantSpamRepository.findTopByOrderByFechaCalculoDesc();
        if(spam == null) {
            throw new InternalException("No se encontraron estadisticas de spam");
        }
        return SpamDTO.from(spam);
    }
}
