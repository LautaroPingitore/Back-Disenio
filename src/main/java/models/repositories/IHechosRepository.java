package models.repositories;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Hecho;

import java.util.List;

public interface IHechosRepository {
    public Hecho save(Hecho hecho);
    public Boolean deleteById(Long id);
    public List<Hecho> getAllByPage(PageInputDTO paginacion, FiltroHecho filtro);
    public Hecho getByTitulo(String titulo);
    public Hecho getById(Long id);
    public List<Hecho> getAllHechos();

    public List<Hecho> getHechosSinColeccion();
    public Integer coutAll();
}
