package agregacion.models.dto;

import agregacion.models.entities.LugarA;
import lombok.Data;

@Data
public class LugarCriterioDTO {
    private Long id;
    private String localidad;
    private String ciudad;
    private String provincia;
}
