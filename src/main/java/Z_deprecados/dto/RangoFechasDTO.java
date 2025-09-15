package Z_deprecados.dto;

import lombok.Data;
import _exceptions.validators.FormatoFecha;

@Data
public class RangoFechasDTO {
    @FormatoFecha
    private String fechaInicio;

    @FormatoFecha
    private String fechaFin;
}
