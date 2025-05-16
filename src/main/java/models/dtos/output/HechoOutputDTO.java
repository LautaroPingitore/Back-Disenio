package models.dtos.output;

import lombok.Data;
import models.dtos.LugarDTO;

import java.util.List;
import java.util.Optional;

@Data
public class HechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private Long idCategoria;
    private LugarDTO lugar;
    private String fechaAcontecimiento;
    private String cargaOrigen;
    private List<Long> idEtiquetas;

    private List<String> archivosMultimedia;
    private Long idUsuario;
}
