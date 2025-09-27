package agregacion.models.dto;

import lombok.Data;

@Data
public class CiudadDTO {
    private String id;
    private String ciudad;
    private ProvinciaDTO provincia;
}
