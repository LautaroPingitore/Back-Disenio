package proxy.models.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PPageOutputDTO {
    private Integer page;
    private Integer limit;
    private Integer total;
    private List<SwaggerHechoOutputDTO> data;
}
