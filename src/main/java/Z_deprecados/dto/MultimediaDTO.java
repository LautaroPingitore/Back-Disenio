package Z_deprecados.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MultimediaDTO {
    @NotBlank
    private String url;
    @NotBlank
    private String descripcion;
}
