package models.dtos.output.proxy.response;

import lombok.Data;
import models.dtos.output.proxy.SwaggerHechoOutputDTO;
import java.util.List;

@Data
public class SwaggerHechoResponseDTO {
    private Integer current_page;
    private List<SwaggerHechoOutputDTO> data;
    private String first_page_url;
    private Integer from;
    private Integer last_page;
    private String last_page_url;
    private String next_page_url;
    private String path;
    private Integer per_page;
    private String prev_page_url;
    private Integer to;
    private Integer total;
}