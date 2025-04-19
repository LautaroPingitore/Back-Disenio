package entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Categoria {
    private String nombreCategoria;
    private static List<Categoria> categorias = new ArrayList<>();

    private Categoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public static Categoria obtenerCategoria(String nombreCategoria) {
        for (Categoria categoria : categorias) {
            if (categoria.getNombreCategoria().equalsIgnoreCase(nombreCategoria)) {
                return categoria;
            }
        }
        Categoria nuevaCategoria = new Categoria(nombreCategoria);
        categorias.add(nuevaCategoria);
        return nuevaCategoria;
    }

}
