package dinamica.models.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DCiudadInputDTO {
    @NotBlank(message = "El nombre de la ciudad no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El pais de la ciudad no puede estar vacio")
    private String pais;

    @NotBlank(message = "La provincia de la ciudad no puede estar vacio")
    private String provincia;
}
