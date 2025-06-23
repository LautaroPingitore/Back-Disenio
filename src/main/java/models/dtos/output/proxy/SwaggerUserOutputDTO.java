package models.dtos.output.proxy;

import lombok.Data;

import java.util.Date;

@Data
public class SwaggerUserOutputDTO {
    private Long id;
    private String email;
    private String name;
    private Date email_verified_at;
    private Date created_at;
    private Date updated_at;
}
