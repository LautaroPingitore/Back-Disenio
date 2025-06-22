package models.dtos.input.agregacion;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;


@Data
public class SolicitudInputDTO {
    @NotNull(message = "El idHecho no puede ser nulo")
    @Positive(message = "El idHecho debe ser positivo")
    private Long idHecho;

    @NotBlank
    private String justificacion;
}
