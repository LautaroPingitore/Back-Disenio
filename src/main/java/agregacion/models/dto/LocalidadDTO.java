package agregacion.models.dto;

import lombok.Data;

@Data
public class LocalidadDTO {
    private String id;
    private String nombre;
    private CiudadDTO ciudad;
}
