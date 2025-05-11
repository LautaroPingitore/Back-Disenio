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

import java.util.List;

public interface IColeccionService {
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO);
    public void eliminarColeccion(Long id);
    public PageOutputDTO getAllColecciones(PageInputDTO paginacion);
    public ColeccionOutputDTO updateColeccion(ColeccionInputDTO coleccion);
}
