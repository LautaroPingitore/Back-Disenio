package Z_deprecados.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CiudadInputDTO {
    @NotBlank(message = "El nombre de la ciudad no puede estar vacio")
    private String nombre;
    @NotBlank(message = "El pais no puede estar vacio")
    private String paisOrigen;
}
