package dinamica.models.dto.input;

import dinamica.models.dto.DMultimediaDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import Z_deprecados.dto.MultimediaDTO;
import Z_deprecados.dto.input.CiudadInputDTO;
import _exceptions.validators.FormatoFecha;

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
    private DCiudadInputDTO ciudad;

    @NotBlank(message = "La fecha no puede estar vacio")
    @FormatoFecha
    private String fecha;

    private Boolean publicadoAnonimo;

    private List<String> etiquetas;

    @Valid
    private List<DMultimediaDTO> multimedia;
}
