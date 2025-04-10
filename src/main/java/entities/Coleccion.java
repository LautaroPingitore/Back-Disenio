package entities;
import java.util.List;

public class Coleccion {
    private List<Hecho> hechos;
    private String titulo;
    private String descripcion;

    public Coleccion(List<Hecho> hechos, String titulo, String descripcion) {
        this.hechos = hechos;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public List<Hecho> hechos() {
        return hechos;
    }
}
