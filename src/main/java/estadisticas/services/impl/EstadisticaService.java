package estadisticas.services.impl;

import _exceptions.InternalException;
import estadisticas.models.dto.api.hechos.HechoAgregacionResponse;
import estadisticas.models.dto.api.spam.SpamResponse;
import estadisticas.models.dto.output.CategoriaConMasHechosDTO;
import estadisticas.models.dto.output.ProvinciaConMasHechosConCategoriaDTO;
import estadisticas.models.dto.output.ProvinciaConMasHechosDeColeccionDTO;
import estadisticas.models.dto.output.SpamDTO;
import estadisticas.models.entities.*;
import estadisticas.models.repositories.*;
import estadisticas.services.IDatosService;
import estadisticas.services.IEstadisticaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class EstadisticaService implements IEstadisticaService, IDatosService {
    private ICantSpamRepository cantSpamRepository;
    private ICategoriaConMasHechosRepository categoriaConMasHechosRepository;
    private IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository;
    private IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion;
    private IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria;

    public EstadisticaService(ICantSpamRepository cantSpamRepository,
                              ICategoriaConMasHechosRepository categoriaConMasHechosRepository,
                              IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository,
                              IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion,
                              IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria
    ) {
        this.cantSpamRepository = cantSpamRepository;
        this.categoriaConMasHechosRepository = categoriaConMasHechosRepository;
        this.horaHechosSegunCategoriaRepository = horaHechosSegunCategoriaRepository;
        this.provinciaConMasHechosEnColeccion = provinciaConMasHechosEnColeccion;
        this.provinciaConMasHechosConCategoria = provinciaConMasHechosConCategoria;
    }

    @Override
    @Transactional
    public Boolean generarEstadisticasHechos(List<HechoAgregacionResponse> hechos) {
        return this.categoriaConMasHechos(hechos)
                && this.horaHechosSegunCategoria(hechos)
                && this.provinciaConMasHechosColeccion(hechos)
                && this.provinciaConMasHechosConCategoria(hechos);
    }

    @Override
    @Transactional
    public Boolean generarEstadisticasSpam(List<SpamResponse> spam) {
        return this.cantidadSpam(spam);
    }

    @Override
    public Date ultimaEjecucionEstadisticas() {
        return this.cantSpamRepository.findTopByOrderByFechaCalculoDesc()
                .getFechaCalculo();
    }

    private Boolean provinciaConMasHechosColeccion(List<HechoAgregacionResponse> hechos) {
        Map<String, Map<String, Integer>> mapaColecciones = new HashMap<>();
        Map<String, String> mapaNombreProvincias = new HashMap<>();

        hechos.forEach(h -> {
            var prov = h.getLugar().getLocalidad().getCiudad().getProvincia();

            h.getColeccionesEnLasQueEsta().forEach(c -> {
                mapaColecciones
                        .computeIfAbsent(c, k -> new HashMap<>())
                        .merge(prov.getIdProvincia(), 1, Integer::sum);
            });

            mapaNombreProvincias.putIfAbsent(prov.getIdProvincia(), prov.getProvincia());
        });

        mapaColecciones.forEach((idColeccion, provincias) -> {
           Map.Entry<String, Integer> maxProvincia = provincias.entrySet()
                   .stream()
                   .max(Map.Entry.comparingByValue())
                   .orElse(null);

           if(maxProvincia != null) {
               ProvinciaConMasHechosEnColeccion entity = new ProvinciaConMasHechosEnColeccion();
               entity.setIdColeccion(idColeccion);
               entity.setProvinciaId(maxProvincia.getKey());
               entity.setProvincia(mapaNombreProvincias.get(maxProvincia.getKey()));
               entity.setCantidad(maxProvincia.getValue());

               this.provinciaConMasHechosEnColeccion.save(entity);
           }
        });

        return true;
    }

    private Boolean categoriaConMasHechos(List<HechoAgregacionResponse> hechos) {
        Map<Long, Integer> mapaCantidad = new HashMap<>();
        Map<Long, String> mapaNombres = new HashMap<>();

        hechos.forEach(h -> {
            mapaCantidad.merge(h.getIdHecho(), 1, Integer::sum);
            mapaNombres.putIfAbsent(h.getIdHecho(), h.getCategoria().getNombre());
        });

        Map.Entry<Long, Integer> maxCategoria = mapaCantidad.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        if(maxCategoria.getKey() != null) {
            CategoriaConMasHechos entity = new CategoriaConMasHechos();
            entity.setIdCategoria(maxCategoria.getKey());
            entity.setCategoria(mapaNombres.get(maxCategoria.getKey()));
            entity.setCantidad(maxCategoria.getValue());
            this.categoriaConMasHechosRepository.save(entity);

            return true;
        } else {
            return false;
        }
    }

    private Boolean provinciaConMasHechosConCategoria(List<HechoAgregacionResponse> hechos) {
        Map<Long, Map<String, Integer>> mapaCantidad = new HashMap<>();
        Map<Long, String> mapaNombreCat = new HashMap<>();
        Map<String, String> mapaNombreProv = new HashMap<>();

        hechos.forEach(h -> {
            var prov = h.getLugar().getLocalidad().getCiudad().getProvincia();
            mapaCantidad
                    .computeIfAbsent(h.getCategoria().getId(), k -> new HashMap<>())
                    .merge(prov.getIdProvincia(), 1, Integer::sum);

            mapaNombreCat.putIfAbsent(h.getCategoria().getId(), h.getCategoria().getNombre());
            mapaNombreProv.putIfAbsent(prov.getIdProvincia(), prov.getProvincia());
        });

        mapaCantidad.forEach((idProvincia, provincias) -> {
              Map.Entry<String, Integer> maxProvincia = provincias.entrySet()
                     .stream()
                     .max(Map.Entry.comparingByValue())
                     .orElse(null);

              if(maxProvincia != null) {
                ProvinciaConMasHechosConCategoria entity = new ProvinciaConMasHechosConCategoria();
                entity.setIdCategoria(idProvincia);
                entity.setCategoria(mapaNombreCat.get(idProvincia));

                entity.setIdProvincia(maxProvincia.getKey());
                entity.setProvincia(mapaNombreProv.get(maxProvincia.getKey()));
                entity.setCantidad(maxProvincia.getValue());

                this.provinciaConMasHechosConCategoria.save(entity);
              }
        });

        return true;
    }

    private Boolean horaHechosSegunCategoria(List<HechoAgregacionResponse> hechos) {
        Map<Long, Map<Integer, Integer>> resultado = new HashMap<>();
        Map<Long, String> mapaNombres = new HashMap<>();

        hechos.forEach(h -> {
            Long categoria = h.getCategoria().getId();
            Calendar cal = Calendar.getInstance();
            cal.setTime(h.getFechaAcontecimiento());
            int hora = cal.get(Calendar.HOUR_OF_DAY);

            resultado
                    .computeIfAbsent(categoria, k -> new HashMap<>())
                    .merge(hora, 1, Integer::sum);

            mapaNombres.putIfAbsent(categoria, h.getCategoria().getNombre());
        });

        resultado.forEach((idCategoria, horas) -> {
            Map.Entry<Integer, Integer> maxHora = horas.entrySet()
                    .stream()
                    .max(Map.Entry.comparingByValue())
                    .orElse(null);

            if(maxHora != null) {
                HoraHechosSegunCategoria entity = new HoraHechosSegunCategoria();
                entity.setIdCategoria(idCategoria);
                entity.setCategoria(mapaNombres.get(idCategoria));

                entity.setHora(maxHora.getKey());
                entity.setCantidad(maxHora.getValue());

                this.horaHechosSegunCategoriaRepository.save(entity);
            }
        });

        return true;
    }

    private Boolean cantidadSpam(List<SpamResponse> spam) {
        AtomicInteger contSpam = new AtomicInteger(0);
        AtomicInteger contNoSpam = new AtomicInteger(0);

        spam.forEach(sp -> {
            if (sp.getSpam()) {
                contSpam.incrementAndGet();
            } else {
                contNoSpam.incrementAndGet();
            }
        });

        CantSpam entity = new CantSpam();
        entity.setCantSpam(contSpam.get());
        entity.setCantNoSpam(contNoSpam.get());

        this.cantSpamRepository.save(entity);
        return true;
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
    public SpamDTO getSpam() {
        var spam = this.cantSpamRepository.findTopByOrderByFechaCalculoDesc();
        if(spam == null) {
            throw new InternalException("No se encontraron estadisticas de spam");
        }
        return SpamDTO.from(spam);
    }
}
