package models.dtos.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Optional;

@Data
public class UsuarioInputDTO {
    @NotBlank
    private String nombre;

    private String apellido;

    @Email
    private String email;

    @Min(0) @Max(120)
    private Integer edad;
}