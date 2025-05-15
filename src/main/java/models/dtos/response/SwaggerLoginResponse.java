package models.dtos.response;

import lombok.Data;

@Data
public class SwaggerLoginResponse {
    private Boolean error;
    private String message;
    private SwaggerLoginDataDTO data;
}