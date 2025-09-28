package dinamica.models.dto.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DLugarInputDTO {
    @NotBlank
    private Long latitud;
    @NotBlank
    private Long longitud;

    @NotBlank(message = "La localidad no puede estar vacio")
    private String localidad;

    @NotBlank(message = "La ciudad no puede estar vacio")
    private String ciudad;

    @NotBlank(message = "La provincia no puede estar vacio")
    private String provincia;
}
