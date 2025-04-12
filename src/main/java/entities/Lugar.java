package entities;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Lugar {
    @Setter
    private double latitud;
    @Setter
    private double longitud;
    private Pais pais;

    public Lugar(double latitud, double longitud, Pais pais) {
        this.latitud = latitud;
        this.longitud = longitud;
        // TODO: Remplazar esto con un metodo que te devuelva el pais
        this.pais = pais;
    }

    private Pais calcularPais() {
        return new Pais("");
    }
}
