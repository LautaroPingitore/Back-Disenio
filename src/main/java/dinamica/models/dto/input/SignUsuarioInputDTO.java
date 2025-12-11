package dinamica.models.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import _exceptions.validators.FormatoFecha;

@Data
@AllArgsConstructor
public class SignUsuarioInputDTO {
    @NotBlank(message = "El nombre de usuario no puede estar vacio")
    private String nombreUsuario;

    @Email(message = "El email debe tener un formato valido")
    @NotBlank(message = "El email no puede estar vacio")
    private String email;

    @NotBlank
    private String contrasenia;

    @FormatoFecha
    private String fechaNacimiento;
}