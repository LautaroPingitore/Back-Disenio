package agregacion.models.dto;

import agregacion.models.entities.MultimediaA;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MultimediaDTO {
    private String url;
    private String descripcion;
    private byte[] datosImagen;
    private String tipoContenido;


    public static MultimediaDTO from(MultimediaA multimedia) {
        MultimediaDTO dto = new MultimediaDTO();
        dto.setUrl(multimedia.getUrl());
        dto.setDescripcion(multimedia.getDescripcion());
        dto.setTipoContenido(multimedia.getTipoContenido());
        dto.setDatosImagen(multimedia.getDatosImagen());
        return dto;
    }
}
