package estadisticas.models.dto.api.hechos;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter @Setter
public class HechoAgregacionResponse {
    private Long idHecho;
    private String titulo;
    private CategoriaAgregacionResponse categoria;
    private LugarAgregacionResponse lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private List<String> coleccionesEnLasQueEsta;
}
