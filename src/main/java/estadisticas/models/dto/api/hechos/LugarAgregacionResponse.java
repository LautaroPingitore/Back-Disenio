package estadisticas.models.dto.api.hechos;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LugarAgregacionResponse {
    private Long id;
    private String localidad;
    private String ciudad;
    private String provincia;
}
