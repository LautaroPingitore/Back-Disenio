package estadisticas.models.dto.output;

import estadisticas.models.entities.ProvinciaConMasHechosEnColeccion;
import lombok.Data;

@Data
public class ProvinciaConMasHechosDeColeccionDTO {
    private String idColeccion;
    private String provincia;
    private Integer cantidad;

    public static ProvinciaConMasHechosDeColeccionDTO from(ProvinciaConMasHechosEnColeccion p) {
        ProvinciaConMasHechosDeColeccionDTO dto = new ProvinciaConMasHechosDeColeccionDTO();
        dto.setIdColeccion(p.getIdColeccion());
        dto.setProvincia(p.getProvincia());
        dto.setCantidad(p.getCantidad());
        return dto;
    }
}
