package agregacion.models.dto;

import agregacion.models.entities.MultimediaA;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MultimediaDTO {
    @NotBlank
    private String url;

    private String descripcion;

    public static MultimediaDTO from(MultimediaA multimedia) {
        MultimediaDTO dto = new MultimediaDTO();
        dto.setUrl(multimedia.getUrl());
        dto.setDescripcion(multimedia.getDescripcion());
        return dto;
    }
}
