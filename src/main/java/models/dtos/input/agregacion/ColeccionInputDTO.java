package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import models.dtos.validadores.ValidEnumNombre;

import java.util.List;

@Data
public class ColeccionInputDTO {
    @NotBlank(message = "El titulo no debe ser nulo")
    private String titulo;

    @NotBlank(message = "La descripcion no debe ser nula")
    private String descripcion;

    @Valid
    @NotNull(message = "El criterio no debe ser nulo")
    private CriterioPertenenciaInputDTO criterios;

    @NotEmpty
    private List<String> fuentes;

    private String metodoConsenso;
}
