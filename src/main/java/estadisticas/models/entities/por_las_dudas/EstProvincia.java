package estadisticas.models.entities.por_las_dudas;

import estadisticas.models.entities.Estadisticas;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Optional;

@Getter @Setter
@NoArgsConstructor
public class EstProvincia extends Estadisticas {
    private String nombre;
    private Integer hechosReportados;

    private Optional<String> idColeccion;
    private Optional<Long> idCategoria;
}
