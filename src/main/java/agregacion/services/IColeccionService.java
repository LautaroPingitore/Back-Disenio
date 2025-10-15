package agregacion.services;

import agregacion.models.dto.input.ColeccionInputDTO;
import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.input.UpdateColeccionInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.entities.FiltroHecho;
import agregacion.models.entities.HechoAgregacion;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IColeccionService {
    ColeccionOutputDTO create(ColeccionInputDTO coleccionInputDTO);
    ColeccionOutputDTO getColeccionById(Long id);
    PageOutputDTO getAllColecciones(Pageable paginacion);
    ColeccionOutputDTO update(Long id, UpdateColeccionInputDTO coleccion);
    void deleteById(Long id);
    Mono<PageOutputDTO> getAllHechosColeccion(Long id, PageInputDTO paginacion, FiltroInputDTO filtro);
    List<HechoAgregacion> getHechosFiltered(PageInputDTO page, List<HechoAgregacion> hechos, FiltroHecho filtro);

    Mono<Void> refactorizarHechosColeccion();

    // Para tests
    Mono<PageOutputDTO> getHechosTotales(PageInputDTO paginacion);
}
