package agregacion.services;

import agregacion.models.dto.input.ColeccionInputDTO;
import agregacion.models.dto.input.FiltroInputDTO;
import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.dto.input.UpdateColeccionInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import agregacion.models.entities.FiltroHecho;
import agregacion.models.entities.HechoAgregacion;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IColeccionService {
    public Mono<ColeccionOutputDTO> create(ColeccionInputDTO coleccionInputDTO);
    public Mono<ColeccionOutputDTO> getColeccionById(String id);
    public Mono<PageOutputDTO> getAllColecciones(PageInputDTO paginacion);
    public Mono<ColeccionOutputDTO> update(String id, UpdateColeccionInputDTO coleccion);
    public Mono<Void> deleteById(String id);
    public Mono<PageOutputDTO> getAllHechosColeccion(String id, PageInputDTO paginacion, FiltroInputDTO filtro);
    public List<HechoAgregacion> getHechosFiltered(PageInputDTO page, List<HechoAgregacion> hechos, FiltroHecho filtro);

    public Mono<Void> refactorizarHechosColeccion();

    // Para tests
    public Mono<PageOutputDTO> getHechosTotales(PageInputDTO paginacion);
}
