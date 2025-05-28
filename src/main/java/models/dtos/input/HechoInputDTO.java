package models.dtos.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import models.dtos.LugarDTO;

import java.util.List;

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

    //son obligatorios??????
    private List<Long> idEtiquetas;
    private List<String> archivosMultimedia;
}

