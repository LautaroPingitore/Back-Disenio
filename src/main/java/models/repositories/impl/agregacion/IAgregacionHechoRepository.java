package models.repositories.impl.agregacion;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Agregacion.HechoAgregacion;

import java.util.List;

public interface IAgregacionHechoRepository {

    public HechoAgregacion save(HechoAgregacion hecho);
    public Boolean deleteById(Long id);
    public List<HechoAgregacion> getAllByPage(PageInputDTO paginacion, FiltroHecho filtro);
    public HechoAgregacion getByTitulo(String titulo);
    public HechoAgregacion getById(Long id);
    public List<HechoAgregacion> getAllHechos();

    public List<HechoAgregacion> getHechosSinColeccion();
    public Integer coutAll();
}
