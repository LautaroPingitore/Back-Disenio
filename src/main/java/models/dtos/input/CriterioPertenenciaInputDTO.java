package models.dtos.input;

import lombok.Data;
import models.dtos.RangoFechasDTO;

import java.util.List;

@Data
public class CriterioPertenenciaInputDTO {
    private List<Long> idCategorias;
    private RangoFechasDTO fechas;
    private List<Long> idPaises;
}
