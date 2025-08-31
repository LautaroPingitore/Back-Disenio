package dinamica.models.dto.output;

import dinamica.models.entities.ProvinciaD;
import lombok.Data;

@Data
public class DProvinciaOutputDTO {
    private Long id_provincia;
    private String provincia;
    private Long id_pais;
    private String paisOrigen;

    public static DProvinciaOutputDTO from(ProvinciaD p) {
        DProvinciaOutputDTO dto = new DProvinciaOutputDTO();
        dto.setId_provincia(p.getId());
        dto.setProvincia(p.getNombre());
        dto.setId_pais(p.getPaisOrigen().getId());
        dto.setPaisOrigen(p.getPaisOrigen().getNombre());
        return dto;
    }
}
