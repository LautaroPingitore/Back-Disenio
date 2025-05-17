package models.repositories;

import models.dtos.input.PageInputDTO;
import models.entities.Coleccion;

import java.util.List;

public interface IColeccionRepository {
    public Coleccion save(Coleccion coleccion);
    public Boolean deleteById(Long id);
    public Coleccion getByTitulo(String titulo);
    public List<Coleccion> getAll();
    public List<Coleccion> getAllByPage(PageInputDTO paginacion);
    public Coleccion getById(Long id);
    public Integer countAll();
}
