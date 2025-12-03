package estadisticas.models.dto.output;

import estadisticas.models.entities.ProvinciaConMasHechosConCategoria;
import lombok.Data;

@Data
public class ProvinciaConMasHechosConCategoriaDTO {
    private String provincia;
    private String categoria;
    private Integer cantidad;

    public static ProvinciaConMasHechosConCategoriaDTO from(ProvinciaConMasHechosConCategoria p) {
        ProvinciaConMasHechosConCategoriaDTO dto = new ProvinciaConMasHechosConCategoriaDTO();
        dto.setProvincia(p.getProvincia());
        dto.setCategoria(p.getCategoria());
        dto.setCantidad(p.getCantidad());
        return dto;
    }
}
