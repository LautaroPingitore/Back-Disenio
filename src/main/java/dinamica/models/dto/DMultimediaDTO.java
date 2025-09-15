package dinamica.models.dto;

import dinamica.models.entities.MultimediaD;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DMultimediaDTO {
    @NotBlank
    private String url;

    private String descripcion;

    public static DMultimediaDTO from(MultimediaD multimedia) {
        DMultimediaDTO dto = new DMultimediaDTO();
        dto.setUrl(multimedia.getUrl());
        dto.setDescripcion(multimedia.getDescripcion());
        return dto;
    }
}
