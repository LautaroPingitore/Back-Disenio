package agregacion.models.dto.input;

import jakarta.validation.Valid;
import lombok.Data;
import Z_deprecados.dto.RangoFechasDTO;
import _exceptions.validators.AlMenosUnAtributo;

@Data
@AlMenosUnAtributo(campos = {"categoria", "fecha", "pais"})
public class CriterioPertenenciaInputDTO {
    private String categoria;
    @Valid
    private RangoFechasDTO fecha;
    private String pais;
}
