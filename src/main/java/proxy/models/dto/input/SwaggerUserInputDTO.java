package proxy.models.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class SwaggerUserInputDTO {
    @Email
    private String email;
    @NotEmpty
    private String password;
}
