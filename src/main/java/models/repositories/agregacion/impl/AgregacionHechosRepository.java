package models.repositories.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Agregacion.HechoAgregacion;
import models.repositories.agregacion.IAgregacionHechoRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("Agregacion")
@Repository
public class AgregacionHechosRepository implements IAgregacionHechoRepository {
    private final Map<Long, HechoAgregacion> hechos = new HashMap<>();
    private final Map<String, Long> hechoToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public HechoAgregacion save(HechoAgregacion hecho) {
        if(hecho.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            hecho.setId(id);
            this.hechos.put(id, hecho);
            this.hechoToId.put(hecho.getTitulo(), id);
        } else {
            this.hechos.put(hecho.getId(), hecho);
            this.hechoToId.put(hecho.getTitulo(), hecho.getId());
        }
        return hecho;
    }

    @Override
    public Boolean deleteById(Long id) {
        if(this.hechos.get(id) == null) return false;

        this.hechoToId.remove(this.hechos.get(id).getTitulo());
        this.hechos.remove(id);
        return true;
    }

    @Override
    public List<HechoAgregacion> getAllByPage(PageInputDTO paginacion, FiltroHecho filtro) {
        List<HechoAgregacion> hechos = new ArrayList<>(this.hechos.values());
        List<HechoAgregacion> hechosFiltrados = hechos.stream().filter(filtro::cumpleConFiltros).toList();

        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(starIndex + paginacion.getLimit(), hechosFiltrados.size());

        return hechosFiltrados.subList(starIndex, endIndex);
    }

    @Override
    public List<HechoAgregacion> getAllHechos() {
        return new ArrayList<>(this.hechos.values());
    }

    @Override
    public List<HechoAgregacion> getHechosSinColeccion() {
        return this.hechos.values()
                .stream()
                .filter(hecho -> !hecho.getEstaEnColeccion())
                .toList();
    }

    @Override
    public HechoAgregacion getByTitulo(String titulo) {
        Long id = this.hechoToId.get(titulo);
        return this.hechos.get(id);
    }

    @Override
    public HechoAgregacion getById(Long id) {
        return this.hechos.get(id);
    }

    @Override
    public Integer coutAll() {
        return this.hechos.size();
    }
}