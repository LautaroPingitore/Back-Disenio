package estadisticas.models.dto.api.hechos;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CiudadAgregacionResponse {
    private String id;
    private String ciudad;
    private ProvinciaAgregacionResponse provincia;
}
