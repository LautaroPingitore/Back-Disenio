package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import lombok.Data;
import models.dtos.RangoFechasDTO;
import models.dtos.validadores.AlMenosUnAtributo;

import java.util.List;

@Data
@AlMenosUnAtributo
public class CriterioPertenenciaInputDTO {
    private List<Long> idCategorias;
    @Valid
    private RangoFechasDTO fechas;
    private List<Long> idPaises;
}
