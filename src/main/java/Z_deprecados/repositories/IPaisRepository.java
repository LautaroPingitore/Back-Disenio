package Z_deprecados.repositories;

import Z_deprecados.entities.Pais;

import java.util.List;

public interface IPaisRepository {
    public Pais save(Pais pais);
    public Boolean deleteByPais(Pais pais);
    public List<Pais> getAll();
    public Pais getByName(String nombrePais);
    public Pais getById(Long id);
}
