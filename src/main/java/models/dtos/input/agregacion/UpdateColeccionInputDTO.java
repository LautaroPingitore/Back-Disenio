package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import lombok.Data;
import models.dtos.validadores.AlMenosUnAtributo;

@Data
@AlMenosUnAtributo(campos = {"titulo", "descripcion", "criterios"})
public class UpdateColeccionInputDTO {

    private String titulo;

    private String descripcion;

    @Valid
    private CriterioPertenenciaInputDTO criterios;
}
