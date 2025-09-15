package dinamica.models.dto.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DLugarInputDTO {
    private Long latitud;
    private Long longitud;

    @Valid
    @NotBlank(message = "La localidad no puede estar vacio")
    private DLocalidadInputDTO localidad;
}
