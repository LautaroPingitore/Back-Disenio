package estadisticas.models.dto.api.hechos;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LocalidadAgregacionResponse {
    private String id;
    private String nombre;
    private CiudadAgregacionResponse ciudad;
}
