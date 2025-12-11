package dinamica.models.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LogUsuarioInputDTO {
    @NotBlank(message = "El nombre de usuario no puede estar vacio")
    private String nombreUsuario;

    @NotBlank(message = "La contrasenia no puede estar vacia")
    private String contrasenia;
}
