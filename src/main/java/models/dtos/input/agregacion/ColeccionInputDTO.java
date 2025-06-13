package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ColeccionInputDTO {
    @NotBlank
    private String titulo;
    @NotBlank
    private String descripcion;
    @Valid @NotNull
    private CriterioPertenenciaInputDTO criterios;
}
