package dinamica.models.entities.validators;

import org.springframework.stereotype.Component;

@Component
public class ValidadorBasico implements IValidadorContrasenia{
    @Override
    public Boolean validarContrasenia(String password) {
        if(password == null) return false;

        // Regex:
        // ^(?=.*[A-Z]) -> al menos una mayúscula
        // (?=.*\\d)    -> al menos un número
        // (?=.*[^a-zA-Z0-9]) -> al menos un caracter especial
        // .{8,}$       -> mínimo 8 caracteres
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,}$";

        return password.matches(regex);
    }

    @Override
    public String requisitosContrasenia() {
        return "La contrasenia debe tener al menos 8 caracteres, una mayúscula, un número y un caracter especial.";
    }
}
