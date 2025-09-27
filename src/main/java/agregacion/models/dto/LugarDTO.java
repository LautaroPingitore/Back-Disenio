package agregacion.models.dto;

import lombok.Data;

@Data
public class LugarDTO {
    private Long id;
    private Long latitud;
    private Long longitud;
    private String localidad;
    private String ciudad;
    private String provincia;
}
