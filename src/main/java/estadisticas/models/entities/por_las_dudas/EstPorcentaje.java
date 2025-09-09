package estadisticas.models.entities.por_las_dudas;

import estadisticas.models.entities.Estadisticas;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

@Getter @Setter
public class EstPorcentaje extends Estadisticas {
    private Double porcentaje;
    private String tipo; // SPAM, NORMALIZACION, CATEGORIA

    private Optional<Long> idCategoria;
    private Optional<Long> idProvincia;
}
