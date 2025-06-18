package models.dtos.input.dinamica;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import models.dtos.LugarDTO;
import models.dtos.MultimediaDTO;
import models.dtos.input.CiudadInputDTO;
import models.dtos.validadores.AlMenosUnAtributo;
import models.dtos.validadores.FormatoFecha;

import java.util.List;

@Data
@AlMenosUnAtributo
public class SolicitudCambioInputDTO {

    private String titulo;
    private String descripcion;
    private String categoria;
    private CiudadInputDTO ciudad;
    @FormatoFecha
    private String fechaAcontecimiento;

    private List<String> etiquetas;
    private List<MultimediaDTO> archivosMultimedia;
}