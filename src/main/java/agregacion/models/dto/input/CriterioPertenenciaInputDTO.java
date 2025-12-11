package agregacion.models.dto.input;

import agregacion.models.dto.LugarCriterioDTO;
import agregacion.models.dto.LugarDTO;
import agregacion.models.dto.RangoFechaDTO;
import jakarta.validation.Valid;
import lombok.Data;
import _exceptions.validators.AlMenosUnAtributo;

@Data
@AlMenosUnAtributo(campos = {"categoria", "fecha", "pais"})
public class CriterioPertenenciaInputDTO {
    private String categoria;
    @Valid
    private RangoFechaDTO fecha;
    @Valid
    private LugarCriterioDTO lugar;
}
