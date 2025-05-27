package models.dtos.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import models.dtos.LugarDTO;

import java.util.List;
import java.util.Optional;

@Data
public class HechoInputDTO {
    @NotBlank
    private String titulo;

    @NotBlank
    private String descripcion;

    @NotBlank
    private String nombreCategoria;

    @Valid
    private LugarDTO lugar;

    @NotBlank
    @Pattern(regexp = "\\d{2}/\\d{2}/\\d{4}", message = "La fecha debe tener formato DD/MM/YYYY")
    private String fechaAcontecimiento;

    @NotNull
    private List<Long> idEtiquetas;
    @NotNull
    private List<String> archivosMultimedia;
}

