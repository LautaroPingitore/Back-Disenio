package models.dtos;

import lombok.Data;
import models.dtos.validadores.FormatoFecha;

@Data
public class RangoFechasDTO {
    @FormatoFecha
    private String fechaInicio;

    @FormatoFecha
    private String fechaFin;
}
