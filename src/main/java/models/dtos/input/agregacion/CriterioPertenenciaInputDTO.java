package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import lombok.Data;
import models.dtos.RangoFechasDTO;
import models.dtos.validadores.AlMenosUnAtributo;

import java.util.List;

@Data
@AlMenosUnAtributo(campos = {"categorias", "fechas", "paises"})
public class CriterioPertenenciaInputDTO {
    private List<String> categorias;
    @Valid
    private List<RangoFechasDTO> fechas;
    private List<String> paises;
}
