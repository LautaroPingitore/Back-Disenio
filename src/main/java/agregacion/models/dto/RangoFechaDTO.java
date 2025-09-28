package agregacion.models.dto;

import _exceptions.validators.FormatoFecha;
import lombok.Data;

@Data
public class RangoFechaDTO {
    @FormatoFecha
    private String fechaInicio;

    @FormatoFecha
    private String fechaFin;
}
