package Z_deprecados.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Categoria {

    @Setter
    private Long id ;
    private String nombre;

    public Categoria(String nombre) {
        this.nombre = nombre;
    }
}
