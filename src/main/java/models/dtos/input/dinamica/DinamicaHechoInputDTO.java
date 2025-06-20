package models.dtos.input.dinamica;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import models.dtos.LugarDTO;
import models.dtos.MultimediaDTO;
import models.dtos.input.CiudadInputDTO;
import models.dtos.validadores.FormatoFecha;

import java.util.List;

@Data
public class DinamicaHechoInputDTO {
    @NotBlank(message = "El titulo no puede estar vacio")
    private String titulo;

    @NotBlank(message = "La descripcion no puede estar vacio")
    private String descripcion;

    @NotBlank(message = "La categoria no puede estar vacio")
    private String categoria;

    @NotNull(message = "La ciuadad no puede estar vacio")
    @Valid
    private CiudadInputDTO ciudad;

    @NotBlank(message = "La fecha no puede estar vacio")
    @FormatoFecha
    private String fecha;

    @NotBlank(message = "El tipoHecho no puede estar vacio")
    private String tipoHecho;

    private List<String> etiquetas;

    @Valid
    private List<MultimediaDTO> multimedia;
}
