package models.entities.Commons;

import lombok.Data;

@Data
public class Coordenadas {
    private Long latitud;
    private Long longitud;

    public Coordenadas(Long latitud, Long longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }
}
