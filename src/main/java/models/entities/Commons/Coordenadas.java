package models.entities.Commons;

import lombok.Data;

@Data
public class Coordenadas {
    private Double latitud;
    private Double longitud;

    public Coordenadas(Double latitud, Double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }
}
