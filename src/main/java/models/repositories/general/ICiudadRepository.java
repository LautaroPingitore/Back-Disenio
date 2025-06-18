package models.repositories.general;

import models.entities.Commons.Ciudad;

import java.util.List;

public interface ICiudadRepository {
    public Ciudad save(Ciudad ciudad);
    public Ciudad getById(Long id);
    public Ciudad getByNombreAndPaisId(String nombreCiudad, Long idPais);
    public List<Ciudad> findAll();
}
