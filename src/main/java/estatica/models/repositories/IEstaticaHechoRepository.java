package estatica.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import estatica.models.entities.HechoEstatica;
import java.util.List;

public interface IEstaticaHechoRepository {
    public HechoEstatica save(HechoEstatica hecho);
    public List<HechoEstatica> getAllByPage(PageInputDTO paginacion);
    public List<HechoEstatica> getAll();
    public HechoEstatica getByTitulo(String titulo);
    public HechoEstatica getById(Long id);
    public Integer countAll();
}
