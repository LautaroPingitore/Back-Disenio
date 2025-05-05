package models.repositories;

import models.entities.Etiqueta;
import java.util.List;

public interface IEtiquetaRepository {
    public void guardarEtiqueta(Etiqueta etiqueta);
    public void eliminarEtiqueta(Etiqueta etiqueta);
    public Etiqueta obtenerEtiquetaPorNombre(Etiqueta etiqueta);
    public List<Etiqueta> obtenerEtiquetas();
    public Etiqueta obtenerEtiquetaPorId(Long id);
}
