package Z_deprecados.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import Z_deprecados.entities.Multimedia;

@Data
public class MultimediaDTO {
    @NotBlank
    private String url;
    @NotBlank
    private String descripcion;

    public static MultimediaDTO toOutputDTO(Multimedia multimedia) {
        MultimediaDTO dto = new MultimediaDTO();
        dto.setUrl(multimedia.getUrl());
        dto.setDescripcion(multimedia.getDescripcion());
        return dto;
    }
}
