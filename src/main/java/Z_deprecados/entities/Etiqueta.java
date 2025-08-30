package Z_deprecados.entities;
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
