package services.agregacion;

import models.dtos.input.agregacion.ColeccionInputDTO;
import models.dtos.input.agregacion.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.input.agregacion.UpdateColeccionInputDTO;
import models.dtos.output.agregacion.ColeccionOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Agregacion.HechoAgregacion;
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
