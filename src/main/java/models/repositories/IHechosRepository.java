package models.repositories;

import models.dtos.input.PageInputDTO;
import models.entities.FiltroHecho;
import models.entities.Hecho;

import java.util.List;

public interface IHechosRepository {
    public void guardarHecho(Hecho hecho);
    public Boolean eliminarHechoPorId(Long id);
    public List<Hecho> obtenerHechos(PageInputDTO paginacion, FiltroHecho filtro);
    public Hecho obtenerHechoPorNombre(String titulo);
    public Hecho obtenerHechoPorId(Long id);
    public Hecho updateHecho(Long index, Hecho hechoNuevo);
    public List<Hecho> getAllHechos();

    public Integer coutAll();
}
