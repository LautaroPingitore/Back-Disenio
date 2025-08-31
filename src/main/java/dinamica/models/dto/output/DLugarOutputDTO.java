package dinamica.models.dto.output;

import dinamica.models.entities.LugarD;
import lombok.Data;

@Data
public class DLugarOutputDTO {
    private Long id;
    private Long latitud;
    private Long longitud;
    private DCiudadOutputDTO ciudad;

    public static DLugarOutputDTO from(LugarD lugar) {
        DLugarOutputDTO dto = new DLugarOutputDTO();
        dto.setId(lugar.getId());
        dto.setLatitud(lugar.getLatitud());
        dto.setLongitud(lugar.getLongitud());
        dto.setCiudad(DCiudadOutputDTO.from(lugar.getCiudad()));
        return dto;
    }
}
