package entities.Criterios;

import entities.Categoria;
import entities.Criterios.CriterioDePertenencia;
import entities.Hecho;

public class CriterioSegunCategoria implements CriterioDePertenencia {

    private Categoria categoria;

    public CriterioSegunCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getCategoria().getNombreCategoria().equals(this.categoria.getNombreCategoria());
    }
}
