package models.dtos.response;

import lombok.Data;
import models.dtos.output.SwaggerUserOutputDTO;


@Data
public class SwaggerLoginDataDTO {
    private String acces_toke;
    private String token_type;
    private SwaggerUserOutputDTO user;
}
