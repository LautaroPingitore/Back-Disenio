package models.dtos.input;

import lombok.Data;
import models.dtos.LugarDTO;

import java.util.List;
import java.util.Optional;

@Data
public class HechoInputDTO {
    private String titulo;
    private String descripcion;
    private Long idCategoria;
    private LugarDTO lugar;
    private String fechaAcontecimiento;
    private List<Long> idEtiquetas;

    private List<String> archivosMultimedia;
    private Long idUsuario;
}