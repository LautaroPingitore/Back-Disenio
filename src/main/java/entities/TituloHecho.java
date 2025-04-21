package entities;


import lombok.Getter;

@Getter
public class TituloHecho {
    public String nombre;

    public TituloHecho(String nombre) {
        this.nombre = nombre;
    }
}
