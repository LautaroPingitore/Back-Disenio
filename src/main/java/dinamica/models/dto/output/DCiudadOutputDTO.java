package dinamica.models.dto.output;

import dinamica.models.entities.CiudadD;
import lombok.Data;

@Data
public class DCiudadOutputDTO {
    private Long id;
    private String ciudad;
    private String paisOrigen;

    public static DCiudadOutputDTO from(CiudadD ciudad) {
        DCiudadOutputDTO dto = new DCiudadOutputDTO();
        dto.setId(ciudad.getId());
        dto.setCiudad(ciudad.getNombre());
        dto.setPaisOrigen(ciudad.getPaisOrigen().getNombre());
        return dto;
    }
}
