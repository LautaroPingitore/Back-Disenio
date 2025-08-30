package Z_deprecados.repositories;

import Z_deprecados.entities.Etiqueta;
import java.util.List;

public interface IEtiquetaRepository {
    public Etiqueta save(Etiqueta etiqueta);
    public Boolean deleteByEtiqueta(Etiqueta etiqueta);
    public Etiqueta getByName(String nombre);
    public List<Etiqueta> getAll();
    public Etiqueta getById(Long id);
}
