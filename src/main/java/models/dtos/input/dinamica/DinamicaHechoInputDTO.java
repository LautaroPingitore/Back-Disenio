package models.dtos.input.dinamica;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import models.dtos.LugarDTO;
import models.dtos.MultimediaDTO;
import models.dtos.input.CiudadInputDTO;
import models.dtos.validadores.FormatoFecha;

import java.util.List;

@Data
public class DinamicaHechoInputDTO {
    @NotBlank
    private String titulo;
    @NotBlank
    private String descripcion;
    @NotBlank
    private String categoria;
    @NotBlank @Valid
    private CiudadInputDTO ciudad;
    @NotBlank @FormatoFecha
    private String fecha;
    @NotBlank
    private String tipoHecho;

    private List<String> etiquetas;
    private Long idUsuario;
    private List<MultimediaDTO> multimedia;
}
