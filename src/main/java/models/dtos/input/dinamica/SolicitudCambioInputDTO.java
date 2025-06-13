package models.dtos.input.dinamica;

import lombok.Data;
import models.dtos.LugarDTO;

import java.util.List;

@Data
public class SolicitudCambioInputDTO {

    private String titulo;
    private String descripcion;
    private Long idCategoria;
    private LugarDTO lugar;
    private String fechaAcontecimiento;
    private List<Long> idEtiquetas;
    private List<String> archivosMultimedia;
}