package models.repositories.estatica;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Hecho;
import models.repositories.IHechosRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("Estatica")
@Repository
public class EstaticaHechoRepository implements IHechosRepository {
    private final Map<Long, Hecho> hechos = new HashMap<>();
    private final Map<String, Long> hechoToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);


    @Override
    public Hecho save(Hecho hecho) {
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
    public List<Hecho> getAllByPage(PageInputDTO paginacion, FiltroHecho filtro) {
//        List<Hecho> hechos = new ArrayList<>(this.hechos.values());
//        List<Hecho> hechosFiltrados = hechos.stream().filter(filtro::cumpleConFiltros).toList();
//
//        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
//        int endIndex = Math.min(starIndex + paginacion.getLimit(), hechosFiltrados.size());
//
//        return hechosFiltrados.subList(starIndex, endIndex);
        return null;
    }

    @Override
    public List<Hecho> getAllHechos() {
        return new ArrayList<>(this.hechos.values());
    }

    @Override
    public List<Hecho> getHechosSinColeccion() {
        return this.hechos.values()
                .stream()
                .filter(hecho -> !hecho.getEstaEnColeccion())
                .toList();
    }

    @Override
    public Hecho getByTitulo(String titulo) {
        Long id = this.hechoToId.get(titulo);
        return this.hechos.get(id);
    }

    @Override
    public Hecho getById(Long id) {
        return this.hechos.get(id);
    }

    @Override
    public Integer coutAll() {
        return this.hechos.size();
    }
}