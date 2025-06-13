package models.dtos.input.proxy;

import lombok.Data;

@Data
public class SwaggerUserInputDTO {
    private String email;
    private String password;

    public SwaggerUserInputDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
