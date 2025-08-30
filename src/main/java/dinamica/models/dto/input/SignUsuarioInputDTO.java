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

    // TODO: Se puede agregar una forma para validar contrasenia (mas de 8 caracteres, un especial, etc)
    @NotBlank
    private String contrasenia;

    @FormatoFecha
    private String fechaNacimiento;
}