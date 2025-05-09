package services;

import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.Utils.Page;

import java.util.List;

public interface IHechoService {
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);
    public void eliminarHecho(Long id);
    public List<HechoOutputDTO> getAllHechos(Page paginacion, FiltroInputDTO filtro);
    public HechoOutputDTO updateHecho(HechoInputDTO hecho);
}