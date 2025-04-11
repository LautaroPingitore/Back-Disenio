package entities;

public class Lugar {
    private double latitud;
    private double longitud;

    public Lugar(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String pais() {
        return "argentina"; // te hace un calculo y te dice en que pais esta
    }

    public String ciudad() {
        return "Argentina"; // te hace un calculo y te dice en que ciudad esta
    }

    // TODO hacer logica para recibir un lugar y retornar si estan en el mismo pais o no
    public boolean estaEnElMismoPais(Lugar lugar){
        return false;
    }
}
