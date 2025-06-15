package models.dtos.input.dinamica;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioInputDTO {
    @NotBlank
    private String nombre;
    @Email
    private String email;

    @Min(0) @Max(120)
    private Integer edad;

    private Boolean admin = false;
}