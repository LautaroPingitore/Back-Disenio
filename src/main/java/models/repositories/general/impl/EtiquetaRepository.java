package models.repositories.general.impl;

import models.entities.Commons.Etiqueta;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import models.repositories.general.IEtiquetaRepository;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("General")
@Repository
public class EtiquetaRepository implements IEtiquetaRepository {
    private final Map<Long, Etiqueta> etiquetas = new HashMap<>();
    private final Map<String, Long> etiquetaToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Etiqueta save(Etiqueta etiqueta) {
        if(etiqueta.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            etiqueta.setId(id);
            this.etiquetas.put(id, etiqueta);
            this.etiquetaToId.put(etiqueta.getNombre(), id);
        } else {
            this.etiquetas.put(etiqueta.getId(), etiqueta);
            this.etiquetaToId.put(etiqueta.getNombre(), etiqueta.getId());
        }
        return etiqueta;
    }

    @Override
    public Boolean deleteByEtiqueta(Etiqueta etiqueta) {
        if(etiqueta.getId() == null) return false;
        if(this.etiquetas.get(etiqueta.getId()) == null) return false;

        this.etiquetas.remove(etiqueta.getId());
        this.etiquetaToId.remove(etiqueta.getNombre());
        return true;
    }

    @Override
    public Etiqueta getByName(String name) {
        Long id = this.etiquetaToId.get(name);
        return this.etiquetas.get(id);
    }

    @Override
    public List<Etiqueta> getAll() {
        return new ArrayList<>(this.etiquetas.values());
    }

    @Override
    public Etiqueta getById(Long id) {
        return this.etiquetas.get(id);
    }
}
