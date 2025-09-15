package dinamica.models.dto.input;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class SubscriptorInputDTO {
    @NotEmpty
    private String url;
    @NotEmpty
    private String header;
    @NotEmpty
    private String token;
}
