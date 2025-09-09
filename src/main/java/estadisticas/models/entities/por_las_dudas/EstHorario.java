package estadisticas.models.entities.por_las_dudas;

import estadisticas.models.entities.Estadisticas;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.Optional;

@Getter @Setter
public class EstHorario extends Estadisticas {
    private LocalTime hora;
    private Integer hechosReportados;

    private Optional<String> idColeccion;
    private Optional<Long> idCategoria;
}
