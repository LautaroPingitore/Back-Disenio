package dinamica.models.dto.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DLugarInputDTO {
    @NotNull
    private Long latitud;
    @NotNull
    private Long longitud;

    @NotBlank(message = "La localidad no puede estar vacio")
    private String localidad;

    @NotBlank(message = "La ciudad no puede estar vacio")
    private String ciudad;

    @NotBlank(message = "La provincia no puede estar vacio")
    private String provincia;
}
