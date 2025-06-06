package models.entities.Commons;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Etiqueta {
    private Long id;
    private String nombre;

    public Etiqueta(String nombre) {
        this.nombre = nombre;
    }
}
