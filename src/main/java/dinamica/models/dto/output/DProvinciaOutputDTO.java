package dinamica.models.dto.output;

import dinamica.models.entities.ProvinciaD;
import lombok.Data;

@Data
public class DProvinciaOutputDTO {
    private String id_provincia;
    private String provincia;

    public static DProvinciaOutputDTO from(ProvinciaD p) {
        DProvinciaOutputDTO dto = new DProvinciaOutputDTO();
        dto.setId_provincia(p.getId());
        dto.setProvincia(p.getNombre());
        return dto;
    }
}