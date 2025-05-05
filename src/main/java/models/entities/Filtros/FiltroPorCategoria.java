package models.entities.Filtros;

import models.entities.Categoria;
import models.entities.Hecho;

public class FiltroPorCategoria implements FiltroHecho {

    private Categoria categoria;

    public FiltroPorCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public Boolean cumpleConElFiltro(Hecho hecho) {
        return hecho.getCategoria().getNombre().equals(this.categoria.getNombre());
    }
}
