package models.dtos.input.dinamica;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import models.dtos.LugarDTO;
import models.dtos.validadores.FormatoFecha;

import java.util.List;

@Data
public class SolicitudCambioInputDTO {

    @NotBlank
    private String titulo;
    @NotBlank
    private String descripcion;
    @NotBlank
    private Long idCategoria;
    @NotBlank
    private LugarDTO lugar;
    @NotBlank @FormatoFecha
    private String fechaAcontecimiento;

    private List<Long> idEtiquetas;
    private List<String> archivosMultimedia;
}