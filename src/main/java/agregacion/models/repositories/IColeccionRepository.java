package agregacion.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.entities.Coleccion;

import java.util.List;

public interface IColeccionRepository {
    public Coleccion save(Coleccion coleccion);
    public Boolean deleteById(String id);
    public Coleccion getByTitulo(String titulo);
    public List<Coleccion> getAll();
    public List<Coleccion> getAllByPage(PageInputDTO paginacion);
    public Coleccion getById(String id);
    public Integer countAll();
}
