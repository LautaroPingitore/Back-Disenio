package agregacion.models.dto.output;

import agregacion.models.dto.output.AProvinciaOutputDTO;
import agregacion.models.entities.CiudadA;
import lombok.Data;

@Data
public class ACiudadOutputDTO {
    private String id;
    private String ciudad;
    private AProvinciaOutputDTO provincia;

    public static agregacion.models.dto.output.ACiudadOutputDTO from(CiudadA ciudad) {
        agregacion.models.dto.output.ACiudadOutputDTO dto = new agregacion.models.dto.output.ACiudadOutputDTO();
        dto.setId(ciudad.getId());
        dto.setCiudad(ciudad.getNombre());
        dto.setProvincia(AProvinciaOutputDTO.from(ciudad.getProvincia()));
        return dto;
    }
}

