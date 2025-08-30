package proxy.models.dto.output.response;

import lombok.Data;
import proxy.models.dto.output.SwaggerUserOutputDTO;


@Data
public class SwaggerLoginDataDTO {
    private String access_token;
    private String token_type;
    private SwaggerUserOutputDTO user;
}
