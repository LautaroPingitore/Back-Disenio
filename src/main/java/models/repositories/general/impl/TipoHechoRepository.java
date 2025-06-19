package models.repositories.general.impl;

import models.entities.Commons.TipoHecho;
import models.repositories.general.ITipoHechoRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("General")
@Repository
public class TipoHechoRepository implements ITipoHechoRepository {
    private final Map<Long, TipoHecho> tiposHechos = new HashMap<>();
    private final Map<String, Long> tipoToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public TipoHecho save(TipoHecho tipoHecho) {
        if(tipoHecho.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            tipoHecho.setId(id);
            this.tiposHechos.put(id, tipoHecho);
            this.tipoToId.put(tipoHecho.getTipoHecho(), id);
        } else {
            this.tiposHechos.put(tipoHecho.getId(), tipoHecho);
            this.tipoToId.put(tipoHecho.getTipoHecho(), tipoHecho.getId());
        }
        return tipoHecho;
    }

    @Override
    public Boolean deleteByTipo(TipoHecho tipoHecho) {
        if(tipoHecho.getId() == null) return false;
        if(this.tiposHechos.get(tipoHecho.getId()) == null) return false;

        this.tiposHechos.remove(tipoHecho.getId());
        this.tipoToId.remove(tipoHecho.getTipoHecho());
        return true;
    }

    @Override
    public List<TipoHecho> getAll() {
        return new ArrayList<>(this.tiposHechos.values());
    }

    @Override
    public TipoHecho getByTipo(String tipoHecho) {
        Long id = this.tipoToId.get(tipoHecho);
        return this.tiposHechos.get(id);
    }

    @Override
    public TipoHecho getById(Long id) {
        return this.tiposHechos.get(id);
    }
}
