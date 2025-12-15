package agregacion.models.entities;

import agregacion.models.dto.MultimediaDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class MultimediaA {
    private String url;
    private String descripcion;

    @Lob // Indica que es un objeto grande (Large Object)
    @Column(columnDefinition = "LONGBLOB")
    private byte[] datosImagen;
    private String tipoContenido;

    public static MultimediaA fromDTO(MultimediaDTO m) {
        MultimediaA multimedia = new MultimediaA();
        multimedia.setUrl(m.getUrl());
        multimedia.setDescripcion(m.getDescripcion());
        multimedia.setTipoContenido(m.getTipoContenido());
        multimedia.setDatosImagen(m.getDatosImagen());
        return multimedia;

    }
}
