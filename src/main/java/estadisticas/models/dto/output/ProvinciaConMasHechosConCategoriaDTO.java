package estadisticas.models.dto.output;

import estadisticas.models.entities.ProvinciaConMasHechosConCategoria;
import lombok.Data;

@Data
public class ProvinciaConMasHechosConCategoriaDTO {
    private String idProvincia;
    private String provincia;

    private Long idCategoria;
    private String categoria;

    private Integer cantidad;

    public static ProvinciaConMasHechosConCategoriaDTO from(ProvinciaConMasHechosConCategoria p) {
        ProvinciaConMasHechosConCategoriaDTO dto = new ProvinciaConMasHechosConCategoriaDTO();
        dto.setIdProvincia(p.getIdProvincia());
        dto.setProvincia(p.getProvincia());
        dto.setIdCategoria(p.getIdCategoria());
        dto.setCategoria(p.getCategoria());
        dto.setCantidad(p.getCantidad());
        return dto;
    }
}
