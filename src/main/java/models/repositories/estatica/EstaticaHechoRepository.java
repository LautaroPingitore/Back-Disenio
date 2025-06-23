package models.repositories.estatica;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Estatica.HechoEstatica;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("Estatica")
@Repository
public class EstaticaHechoRepository implements IEstaticaHechoRepository {
    private final Map<Long, HechoEstatica> hechos = new HashMap<>();
    private final Map<String, Long> hechoToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);


    @Override
    public HechoEstatica save(HechoEstatica hecho) {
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
    public List<HechoEstatica> getAllByPage(PageInputDTO paginacion) {
        List<HechoEstatica> hechos = new ArrayList<>(this.hechos.values());

        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(starIndex + paginacion.getLimit(), hechos.size());

        return hechos.subList(starIndex, endIndex);
    }

    @Override
    public List<HechoEstatica> getAll() {
        return new ArrayList<>(this.hechos.values());
    }

    @Override
    public HechoEstatica getByTitulo(String titulo) {
        Long id = this.hechoToId.get(titulo);
        return this.hechos.get(id);
    }

    @Override
    public HechoEstatica getById(Long id) {
        return this.hechos.get(id);
    }

    @Override
    public Integer countAll() {
        return this.hechos.size();
    }
}