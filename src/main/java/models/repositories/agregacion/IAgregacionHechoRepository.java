package models.repositories.agregacion;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.CargaOrigen;

import java.util.List;

public interface IAgregacionHechoRepository {

    public HechoAgregacion save(HechoAgregacion hecho);
    public HechoAgregacion update(HechoAgregacion hecho, Long id, CargaOrigen cargaOrigen);
    public Boolean deleteById(Long id);
    public List<HechoAgregacion> getAllByPage(PageInputDTO paginacion, FiltroHecho filtro);
    public HechoAgregacion getByTitulo(String titulo);
    public HechoAgregacion getById(Long id);
    public HechoAgregacion getByOrigen(CargaOrigen cargaOrigen, Long idFuente);
    public List<HechoAgregacion> getAllHechos();

    public List<HechoAgregacion> getHechosSinColeccion();
    public Integer countAll();
}
