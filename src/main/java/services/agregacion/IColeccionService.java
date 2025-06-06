package services.agregacion;

import models.dtos.input.ColeccionInputDTO;
import models.dtos.input.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Hecho;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IColeccionService {
    public Mono<ColeccionOutputDTO> create(ColeccionInputDTO coleccionInputDTO);
    public void deleteById(String id);
    public Mono<PageOutputDTO> getAllColecciones(PageInputDTO paginacion);
    public Mono<ColeccionOutputDTO> updateColeccion(ColeccionInputDTO coleccion);
    public Mono<PageOutputDTO> getAllHechosColeccion(String id, PageInputDTO paginacion, FiltroInputDTO filtro);
    public List<Hecho> getHechosFiltered(PageInputDTO page, List<Hecho> hechos, FiltroHecho filtro);

    public Mono<Void> refactorizarHechosColeccion();
}
