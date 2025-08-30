package agregacion.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.entities.FiltroHecho;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.CargaOrigen;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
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
