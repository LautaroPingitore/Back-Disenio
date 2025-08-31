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

    @Valid
    @NotNull(message = "El lugar no puede estar vacio")
    private DLugarInputDTO lugar;

    @NotBlank(message = "La fecha no puede estar vacio")
    @FormatoFecha
    private String fecha;

    private Boolean publicadoAnonimo = true;

    private List<String> etiquetas = List.of();

    @Valid
    private List<DMultimediaDTO> multimedia = List.of();
}
