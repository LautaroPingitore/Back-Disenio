package dinamica.models.dto.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DLocalidadInputDTO {
    @NotNull
    private String nombre;

    @NotNull @Valid
    private DCiudadInputDTO ciudad;
}
