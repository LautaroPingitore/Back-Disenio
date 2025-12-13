package estadisticas.models.dto.output;

import estadisticas.models.entities.DiaHechosSegunCategoria;
import lombok.Data;

@Data
public class DiaHechosSegunCategoriaDTO {
    private Integer dia;
    private String categoria;
    private Integer cantidad;

    public static DiaHechosSegunCategoriaDTO from(DiaHechosSegunCategoria entity) {
        DiaHechosSegunCategoriaDTO dto = new DiaHechosSegunCategoriaDTO();
        dto.setDia(entity.getDia());
        dto.setCategoria(entity.getCategoria());
        dto.setCantidad(entity.getCantidad());
        return dto;
    }
}
