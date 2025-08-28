package models.dtos.input.dinamica;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import models.dtos.validadores.FormatoFecha;

import java.sql.Date;

@Data
public class UsuarioInputDTO {
    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;

    private String apellido;

    @Email(message = "El email debe tener un formato valido")
    private String email;

    // TODO: Se puede agregar una forma para validar contrasenia (mas de 8 caracteres, un especial, etc)
    @NotBlank
    private String contrasenia;

    @FormatoFecha
    private String fechaNacimiento;

    private Boolean admin = false;
}