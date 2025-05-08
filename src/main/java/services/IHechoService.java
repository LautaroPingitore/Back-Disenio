package services;

import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;

import java.awt.print.Pageable;
import java.util.List;

public interface IHechoService {
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);
    public void eliminarHecho(Long id);
    public List<HechoOutputDTO> getAllHechos(Long idCategoria, String fechaInicio, String fechaFin, Long idPais, String cargaOrigen);
    public HechoOutputDTO updateHecho(HechoInputDTO hecho);
}