package models.dtos.input.dinamica;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioInputDTO {
    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;
    @Email(message = "El email debe tener un formato valido")
    private String email;

    // TODO: Se puede agregar una forma para validar contrasenia (mas de 8 caracteres, un especial, etc)
    @NotBlank
    private String contrasenia;

    @Min(value = 0, message = "La edad no puede ser menor a 0")
    @Max(value = 120, message = "La edad no puede ser mayor a 120")
    private Integer edad;

    private Boolean admin = false;
}