package models.repositories.general.impl;

import models.entities.Commons.Ciudad;
import models.entities.Commons.Pais;
import models.repositories.general.ICiudadRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CiudadRepository implements ICiudadRepository {
    private final Map<Long, Ciudad> ciudades = new HashMap<>();
    private final Map<String, Long> ciudadToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Ciudad save(Ciudad ciudad) {
        if(ciudad.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            ciudad.setId(id);
            this.ciudades.put(id, ciudad);
            this.ciudadToId.put(ciudad.getNombre(), id);
        } else {
            this.ciudades.put(ciudad.getId(), ciudad);
            this.ciudadToId.put(ciudad.getNombre(), ciudad.getId());
        }
        return ciudad;
    }

    @Override
    public Ciudad getById(Long id) {
        return this.ciudades.get(id);
    }

    @Override
    public Ciudad getByNombre(String nombreCiudad) {
        return this.ciudades.get(this.ciudadToId.get(nombreCiudad));
    }

    @Override
    public List<Ciudad> findAll() {
        return new ArrayList<>(this.ciudades.values());
    }
}
