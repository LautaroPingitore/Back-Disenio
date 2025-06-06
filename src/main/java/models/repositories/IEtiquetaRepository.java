package models.repositories;

import models.entities.Commons.Etiqueta;
import java.util.List;

public interface IEtiquetaRepository {
    public Etiqueta save(Etiqueta etiqueta);
    public Boolean deleteByEtiqueta(Etiqueta etiqueta);
    public Etiqueta getByEtiqueta(Etiqueta etiqueta);
    public List<Etiqueta> getAll();
    public Etiqueta getById(Long id);
}
