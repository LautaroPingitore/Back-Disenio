package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Categoria {

    @Setter
    private Long id ;
    private String nombre;

    public Categoria(String nombre) {
        this.nombre = nombre;
    }
}
