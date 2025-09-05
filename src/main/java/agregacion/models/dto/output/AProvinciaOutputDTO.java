package agregacion.models.dto.output;

import agregacion.models.entities.ProvinciaA;
import lombok.Data;

@Data
public class AProvinciaOutputDTO {
    private String id_provincia;
    private String provincia;

    public static agregacion.models.dto.output.AProvinciaOutputDTO from(ProvinciaA p) {
        agregacion.models.dto.output.AProvinciaOutputDTO dto = new agregacion.models.dto.output.AProvinciaOutputDTO();
        dto.setId_provincia(p.getId());
        dto.setProvincia(p.getNombre());
        return dto;
    }
}