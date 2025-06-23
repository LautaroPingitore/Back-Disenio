package models.dtos.output.proxy.response;

import lombok.Data;

import java.util.Optional;

@Data
public class SwaggerResponse {
    private Boolean error;
    private String message;
    private Optional<SwaggerLoginDataDTO> data;
}