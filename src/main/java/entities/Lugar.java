package entities;

public class Lugar {
    private Integer latitud;
    private Integer longitud;

    public Lugar(Integer latitud, Integer longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String pais() {
        return "argentina"; // te hace un calculo y te dice en que pais esta
    }

    public String ciudad() {
        return "Argentina"; // te hace un calculo y te dice en que ciudad esta
    }
}
