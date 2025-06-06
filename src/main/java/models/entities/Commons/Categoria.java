package models.entities.Commons;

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
