package models.repositories.general.impl;

import models.entities.Commons.Ciudad;
import models.entities.Commons.Pais;
import models.repositories.general.ICiudadRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Profile("General")
@Repository
public class CiudadRepository implements ICiudadRepository {
    private final Map<Long, Ciudad> ciudades = new HashMap<>();

    private final Map<String, Long> ciudadKeyToId = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Ciudad save(Ciudad ciudad) {
        if(ciudad.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            ciudad.setId(id);
        }

        String key = generateKey(ciudad.getNombre(), ciudad.getPaisOrigen().getId());

        ciudades.put(ciudad.getId(), ciudad);
        ciudadKeyToId.put(key, ciudad.getId());

        return ciudad;
    }

    @Override
    public Ciudad getById(Long id) {
        return ciudades.get(id);
    }

    @Override
    public Ciudad getByNombreAndPaisId(String nombreCiudad, Long paisId) {
        String key = generateKey(nombreCiudad, paisId);
        Long id = ciudadKeyToId.get(key);
        return id != null ? ciudades.get(id) : null;
    }

    @Override
    public List<Ciudad> findAll() {
        return new ArrayList<>(ciudades.values());
    }

    private String generateKey(String nombreCiudad, Long paisId) {
        return nombreCiudad + "|" + paisId;
    }
}