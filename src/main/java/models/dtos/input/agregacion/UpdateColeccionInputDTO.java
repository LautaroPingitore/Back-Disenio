package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import lombok.Data;
import models.dtos.validadores.AlMenosUnAtributo;
import models.dtos.validadores.ValidEnumNombre;

import java.util.List;

@Data
@AlMenosUnAtributo(campos = {"titulo", "descripcion", "criterios"})
public class UpdateColeccionInputDTO {

    private String titulo;

    private String descripcion;

    @ValidEnumNombre(valores = {"DINAMICA", "ESTATICA", "PROXY"},
            message = "El tipo de criterio debe ser uno de los siguientes: DINAMICA, ESTATICA, PROXY")
    private List<String> fuentes;

    @Valid
    private CriterioPertenenciaInputDTO criterios;

    @ValidEnumNombre(valores = {"MULTIPLES MENCIONES", "MAYORIA SIMPLE", "ABSOLUTA"},
            message = "El metodo de consenso debe ser uno de los siguientes: MULTIPLES MENCIONES, MAYORIA SIMPLE, ABSOLUTA")
    private String metodoConsenso;
}
