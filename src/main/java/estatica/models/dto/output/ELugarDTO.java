package estatica.models.dto.output;

import estatica.models.entities.LugarE;
import lombok.Data;

@Data
public class ELugarDTO {
    private Long id;
    private Long latitud;
    private Long longitud;
    private String localidad;
    private String ciudad;
    private String provincia;

    public static ELugarDTO from(LugarE l) {
        ELugarDTO dto = new ELugarDTO();
        dto.setId(l.getId());
        dto.setLatitud(l.getLatitud());
        dto.setLongitud(l.getLongitud());
        dto.setLocalidad(l.getLocalidad());
        dto.setCiudad(l.getCiudad());
        dto.setProvincia(l.getProvincia());
        return dto;
    }
}
