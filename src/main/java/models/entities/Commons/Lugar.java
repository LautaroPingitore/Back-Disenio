package models.entities.Commons;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Lugar {
    @Setter
    private double latitud;
    @Setter
    private double longitud;
    private Pais pais;

    public Lugar(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public Lugar(double latitud, double longitud, Pais pais) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.pais = pais;
    }
}
