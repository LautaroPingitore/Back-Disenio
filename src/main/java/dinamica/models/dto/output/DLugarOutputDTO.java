package dinamica.models.dto.output;

import dinamica.models.entities.LugarD;
import lombok.Data;

@Data
public class DLugarOutputDTO {
    private Long id;
    private Long latitud;
    private Long longitud;
    private String localidad;
    private String ciudad;
    private String provincia;

    public static DLugarOutputDTO from(LugarD lugar) {
        DLugarOutputDTO dto = new DLugarOutputDTO();
        dto.setId(lugar.getId());
        dto.setLatitud(lugar.getLatitud());
        dto.setLongitud(lugar.getLongitud());
        dto.setLocalidad(lugar.getLocalidad());
        dto.setCiudad(lugar.getCiudad());
        dto.setProvincia(lugar.getProvincia());
        return dto;
    }
}
