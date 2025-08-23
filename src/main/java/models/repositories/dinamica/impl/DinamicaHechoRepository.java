package models.repositories.dinamica.impl;

import models.dtos.input.PageInputDTO;
import models.entities.Dinamica.HechoDinamica;
import models.repositories.dinamica.IDinamicaHechoRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("Dinamica")
@Repository
public class DinamicaHechoRepository implements IDinamicaHechoRepository {
    private final Map<Long, HechoDinamica> hechos = new HashMap<>();
    private final Map<String, Long> hechoToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);


    @Override
    public HechoDinamica save(HechoDinamica hecho) {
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
    public HechoDinamica getById(Long id) {
        return this.hechos.get(id);
    }

    @Override
    public HechoDinamica getByTitulo(String titulo) {
        Long id = this.hechoToId.get(titulo);
        return this.hechos.get(id);
    }

    @Override
    public List<HechoDinamica> getAll() {
        return new ArrayList<>(this.hechos.values());
    }

    @Override
    public List<HechoDinamica> getAllByPage(PageInputDTO paginacion) {
        List<HechoDinamica> hechos = new ArrayList<>(this.hechos.values());

        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(starIndex + paginacion.getLimit(), hechos.size());

        return hechos.subList(starIndex, endIndex);
    }

    @Override
    public List<HechoDinamica> getHechosEditables() {
        List<HechoDinamica> hechos = new ArrayList<>(this.hechos.values());

        return hechos.stream().filter(HechoDinamica::getSePuedeModificar).toList();
    }

    @Override
    public Integer countAll() {
        return this.hechos.size();
    }
}
