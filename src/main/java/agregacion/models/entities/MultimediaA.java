package agregacion.models.entities;

import agregacion.models.dto.MultimediaDTO;
import jakarta.persistence.Embeddable;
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

    public static MultimediaA fromDTO(MultimediaDTO m) {
        return new MultimediaA(m.getUrl(), m.getDescripcion());
    }
}
