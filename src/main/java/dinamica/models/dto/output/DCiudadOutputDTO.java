package dinamica.models.dto.output;

import dinamica.models.entities.CiudadD;
import lombok.Data;

@Data
public class DCiudadOutputDTO {
    private String id;
    private String ciudad;
    private DProvinciaOutputDTO provincia;

    public static DCiudadOutputDTO from(CiudadD ciudad) {
        DCiudadOutputDTO dto = new DCiudadOutputDTO();
        dto.setId(ciudad.getId());
        dto.setCiudad(ciudad.getNombre());
        dto.setProvincia(DProvinciaOutputDTO.from(ciudad.getProvincia()));
        return dto;
    }
}
