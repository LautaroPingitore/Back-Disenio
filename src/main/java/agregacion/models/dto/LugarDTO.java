package agregacion.models.dto;

import agregacion.models.entities.LugarA;
import lombok.Data;

@Data
public class LugarDTO {
    private Long id;
    private Double latitud;
    private Double longitud;
    private String localidad;
    private String ciudad;
    private String provincia;

    public static LugarDTO from(LugarA l) {
        LugarDTO lugarDTO = new LugarDTO();
        lugarDTO.setId(l.getId());
        lugarDTO.setLatitud(l.getLatitud());
        lugarDTO.setLongitud(l.getLongitud());
        lugarDTO.setLocalidad(l.getLocalidad());
        lugarDTO.setCiudad(l.getCiudad());
        lugarDTO.setProvincia(l.getProvincia());
        return lugarDTO;
    }
}
