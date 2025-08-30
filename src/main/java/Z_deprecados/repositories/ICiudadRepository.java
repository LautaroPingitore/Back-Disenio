package Z_deprecados.repositories;

import Z_deprecados.entities.Ciudad;

import java.util.List;

public interface ICiudadRepository {
    public Ciudad save(Ciudad ciudad);
    public Ciudad getById(Long id);
    public Ciudad getByNombreAndPaisId(String nombreCiudad, Long idPais);
    public List<Ciudad> findAll();
}
