package models.repositories.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.CargaOrigen;
import models.repositories.agregacion.IAgregacionHechoRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Profile("Agregacion")
@Repository
public class AgregacionHechosRepository implements IAgregacionHechoRepository {
    private final Map<Long, HechoAgregacion> hechos = new HashMap<>();
    private final Map<String, Long> cargaOrigenIdToAgregacionId = new HashMap<>();
    private final Map<String, Long> tituloToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public HechoAgregacion save(HechoAgregacion hecho) {
        Long id = idGenerator.getAndIncrement();
        hecho.setId(id);
        hechos.put(id, hecho);
        tituloToId.put(hecho.getTitulo(), id);

        if (hecho.getCargaOrigen() != null && hecho.getIdFuente() != null) {
            String claveOrigen = generarClaveOrigen(hecho.getCargaOrigen(), hecho.getIdFuente());
            cargaOrigenIdToAgregacionId.put(claveOrigen, id);
        }

        return hecho;
    }

    @Override
    public HechoAgregacion update(HechoAgregacion hecho, Long id, CargaOrigen cargaOrigen) {
        var hechoViejo = this.hechos.get(id);
        hecho.setId(hechoViejo.getId());
        this.hechos.put(id, hecho);
        actualizarMapaNombre(hechoViejo, hecho);
        String clave = this.generarClaveOrigen(cargaOrigen, hecho.getIdFuente());
        this.cargaOrigenIdToAgregacionId.put(clave, hecho.getId());

        return hecho;
    }

    @Override
    public Boolean deleteById(Long id) {
        HechoAgregacion hecho = hechos.get(id);
        if (hecho == null) return false;

        // Eliminar de todos los mapas
        hechos.remove(id);
        tituloToId.remove(hecho.getTitulo());

        if (hecho.getCargaOrigen() != null && hecho.getIdFuente() != null) {
            String claveOrigen = generarClaveOrigen(hecho.getCargaOrigen(), hecho.getIdFuente());
            cargaOrigenIdToAgregacionId.remove(claveOrigen);
        }

        return true;
    }

    @Override
    public List<HechoAgregacion> getAllByPage(PageInputDTO paginacion, FiltroHecho filtro) {
        List<HechoAgregacion> hechosFiltrados = new ArrayList<>(this.hechos.values());

        if (filtro != null) {
            hechosFiltrados = hechosFiltrados.stream()
                    .filter(filtro::cumpleConFiltros)
                    .collect(Collectors.toList());
        }

        int startIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(startIndex + paginacion.getLimit(), hechosFiltrados.size());

        return hechosFiltrados.subList(startIndex, endIndex);
    }

    @Override
    public List<HechoAgregacion> getAllHechos() {
        return new ArrayList<>(hechos.values());
    }

    @Override
    public List<HechoAgregacion> getHechosSinColeccion() {
        return hechos.values().stream()
                .filter(hecho -> hecho.getColeccionesEnLasQueEsta().isEmpty())
                .collect(Collectors.toList());
    }

    @Override
    public HechoAgregacion getByTitulo(String titulo) {
        Long id = tituloToId.get(titulo);
        return id != null ? hechos.get(id) : null;
    }

    @Override
    public HechoAgregacion getById(Long id) {
        return hechos.get(id);
    }

    @Override
    public HechoAgregacion getByOrigen(CargaOrigen cargaOrigen, Long idFuente) {
        if (cargaOrigen == null || idFuente == null) return null;

        String clave = generarClaveOrigen(cargaOrigen, idFuente);
        Long idAgregacion = cargaOrigenIdToAgregacionId.get(clave);
        return idAgregacion != null ? hechos.get(idAgregacion) : null;
    }

    @Override
    public Integer countAll() {
        return hechos.size();
    }

    private String generarClaveOrigen(CargaOrigen cargaOrigen, Long idFuente) {
        return cargaOrigen.name() + "|" + idFuente;
    }

    private void actualizarMapaNombre(HechoAgregacion existente, HechoAgregacion nuevo) {
        // Actualizar mapeo de título si cambió
        if (!existente.getTitulo().equals(nuevo.getTitulo())) {
            tituloToId.remove(existente.getTitulo());
            tituloToId.put(nuevo.getTitulo(), existente.getId());
        }
    }
}