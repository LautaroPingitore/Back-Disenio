package agregacion.models.dto.output;

import agregacion.models.dto.output.ALocalidadOutputDTO;
import agregacion.models.entities.LugarA;
import lombok.Data;

@Data
public class ALugarOutputDTO {
    private Long id;
    private Long latitud;
    private Long longitud;
    private ALocalidadOutputDTO localidad;

    public static agregacion.models.dto.output.ALugarOutputDTO from(LugarA lugar) {
        agregacion.models.dto.output.ALugarOutputDTO dto = new agregacion.models.dto.output.ALugarOutputDTO();
        dto.setId(lugar.getId());
        dto.setLatitud(lugar.getLatitud());
        dto.setLongitud(lugar.getLongitud());
        dto.setLocalidad(ALocalidadOutputDTO.from(lugar.getLocalidad()));
        return dto;
    }
}

