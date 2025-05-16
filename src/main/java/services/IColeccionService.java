package services;

import models.dtos.input.ColeccionInputDTO;
import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.Coleccion;
import models.entities.FiltroHecho;
import models.entities.Hecho;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IColeccionService {
    public Mono<ColeccionOutputDTO> crear(ColeccionInputDTO coleccionInputDTO);
    public void eliminarColeccion(Long id);
    public Mono<PageOutputDTO> getAllColecciones(PageInputDTO paginacion);
    public Mono<ColeccionOutputDTO> updateColeccion(ColeccionInputDTO coleccion);
    public Mono<PageOutputDTO> getAllHechosColeccion(Long id, PageInputDTO paginacion, FiltroInputDTO filtro);
    public List<Hecho> obtenerHechosFiltrados(PageInputDTO page, List<Hecho> hechos, FiltroHecho filtro);

    public Mono<Void> refactorizarHechosColeccion();
}
