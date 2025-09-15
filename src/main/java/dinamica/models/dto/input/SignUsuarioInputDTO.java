package dinamica.models.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import _exceptions.validators.FormatoFecha;

@Data
public class SignUsuarioInputDTO {
    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;

    private String apellido;

    @Email(message = "El email debe tener un formato valido")
    @NotBlank(message = "El email no puede estar vacio")
    private String email;

    @NotBlank
    private String contrasenia;

    @FormatoFecha
    private String fechaNacimiento;
}