package models.repositories.general.impl;

import models.entities.Commons.Pais;
import models.repositories.general.IPaisRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("General")
@Repository
public class PaisRepository implements IPaisRepository {
    private final Map<Long, Pais> paises = new HashMap<>();
    private final Map<String, Long> paisToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Pais save(Pais pais) {
        if(pais.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            pais.setId(id);
            this.paises.put(id, pais);
            this.paisToId.put(pais.getNombre(), id);
        } else {
            this.paises.put(pais.getId(), pais);
            this.paisToId.put(pais.getNombre(), pais.getId());
        }
        return pais;
    }

    @Override
    public Boolean deleteByPais(Pais pais) {
        if(pais.getId() == null) return false;
        if(this.paises.get(pais.getId()) == null) return false;

        this.paises.remove(pais.getId());
        this.paisToId.remove(pais.getNombre());
        return true;
    }

    @Override
    public List<Pais> getAll() {
        return new ArrayList<>(this.paises.values());
    }

    @Override
    public Pais getByName(String nombre) {
        Long id = this.paisToId.get(nombre);
        return this.paises.get(id);
    }

    @Override
    public Pais getById(Long id) {
        return this.paises.get(id);
    }
}
