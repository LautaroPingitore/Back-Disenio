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
    @ValidEnumNombre(valores = {"DINAMICA", "ESTATICA", "PROXY"},
                     message = "El tipo de criterio debe ser uno de los siguientes: DINAMICA, ESTATICA, PROXY")
    private List<String> fuentes;

    @ValidEnumNombre(valores = {"MULTIPLES MENCIONES", "MAYORIA SIMPLE", "ABSOLUTA"},
                     message = "El metodo de consenso debe ser uno de los siguientes: MULTIPLES MENCIONES, MAYORIA SIMPLE, ABSOLUTA")
    private String metodoConsenso;
}
