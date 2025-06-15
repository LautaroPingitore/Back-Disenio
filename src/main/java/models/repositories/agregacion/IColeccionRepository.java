package models.repositories.agregacion;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.Coleccion;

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
