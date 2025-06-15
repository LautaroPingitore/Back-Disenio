package models.repositories.general;

import models.entities.Commons.Ciudad;

import java.util.List;

public interface ICiudadRepository {
    public Ciudad save(Ciudad ciudad);
    public Ciudad getById(Long id);
    public Ciudad getByNombre(String nombreCiudad);
    public List<Ciudad> findAll();
}
