package models.entities.Dinamica.clasesComunes;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Embeddable
public class MultimediaD {
    private String url;
    private String descripcion;
}
