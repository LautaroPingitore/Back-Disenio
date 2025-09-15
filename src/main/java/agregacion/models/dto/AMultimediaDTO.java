package agregacion.models.dto;

import agregacion.models.entities.MultimediaA;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AMultimediaDTO {
    @NotBlank
    private String url;

    private String descripcion;

    public static AMultimediaDTO from(MultimediaA multimedia) {
        AMultimediaDTO dto = new AMultimediaDTO();
        dto.setUrl(multimedia.getUrl());
        dto.setDescripcion(multimedia.getDescripcion());
        return dto;
    }
}
