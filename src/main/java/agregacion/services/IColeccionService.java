package agregacion.services;

import agregacion.models.dto.input.ColeccionInputDTO;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.input.UpdateColeccionInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Mono;

public interface IColeccionService {
    ColeccionOutputDTO create(ColeccionInputDTO coleccionInputDTO);
    ColeccionOutputDTO getColeccionById(String id);
    PageOutputDTO getAllColecciones(Pageable paginacion);
    PageOutputDTO getColeccionesDestacadas(Pageable paginacion);
    ColeccionOutputDTO update(String id, UpdateColeccionInputDTO coleccion);
    void deleteById(String id);

    Mono<Void> refactorizarHechosColeccion();
    // Para tests
    Mono<PageOutputDTO> getHechosTotales(PageInputDTO paginacion);
}
