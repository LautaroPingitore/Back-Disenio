package estadisticas.models.dto.output;

import estadisticas.models.entities.CategoriaConMasHechos;
import lombok.Data;

import java.sql.Date;

@Data
public class CategoriaConMasHechosDTO {
    private String categoria;
    private Integer cantidadHechos;
    private Date fechaCalculo;

    public static CategoriaConMasHechosDTO from(CategoriaConMasHechos c) {
        CategoriaConMasHechosDTO dto = new CategoriaConMasHechosDTO();
        dto.setCategoria(c.getCategoria());
        dto.setCantidadHechos(c.getCantidad());
        dto.setFechaCalculo(c.getFechaCalculo());
        return dto;
    }
}
