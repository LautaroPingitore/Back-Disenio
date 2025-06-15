package models.dtos.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CiudadInputDTO {
    @NotBlank
    private String nombre;
    @NotBlank
    private String paisOrigen;
}
