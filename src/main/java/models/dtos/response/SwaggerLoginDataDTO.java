package models.dtos.response;

import lombok.Data;
import models.dtos.output.proxy.SwaggerUserOutputDTO;


@Data
public class SwaggerLoginDataDTO {
    private String access_token;
    private String token_type;
    private SwaggerUserOutputDTO user;
}
