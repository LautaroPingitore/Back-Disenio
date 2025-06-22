package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import lombok.Data;
import models.dtos.RangoFechasDTO;
import models.dtos.validadores.AlMenosUnAtributo;

@Data
@AlMenosUnAtributo(campos = {"categoria", "fecha", "pais"})
public class CriterioPertenenciaInputDTO {
    private String categoria;
    @Valid
    private RangoFechasDTO fecha;
    private String pais;
}
