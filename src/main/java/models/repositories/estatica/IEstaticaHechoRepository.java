package models.repositories.estatica;

import models.dtos.input.PageInputDTO;
import models.entities.Estatica.HechoEstatica;
import java.util.List;

public interface IEstaticaHechoRepository {
    public HechoEstatica save(HechoEstatica hecho);
    public List<HechoEstatica> getAllByPage(PageInputDTO paginacion);
    public List<HechoEstatica> getAll();
    public HechoEstatica getByTitulo(String titulo);
    public HechoEstatica getById(Long id);
    public Integer countAll();
}
