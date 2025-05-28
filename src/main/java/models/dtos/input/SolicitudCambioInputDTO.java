package models.dtos.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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