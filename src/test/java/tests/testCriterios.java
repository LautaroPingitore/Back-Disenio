package tests;


import entities.*;
import entities.Criterios.CriterioSegunCategoria;
import entities.Criterios.CriterioSegunFecha;
import entities.Criterios.CriterioSegunLugar;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class testCriterios {

    // para que se usa el csv en este test?
    ManejoCsv manejoCsv = new ManejoCsv();
    String pathCsv = "desastres_tecnologicos_argentina.csv";
    List<Hecho> listaHechos = new ArrayList<Hecho>(manejoCsv.importarCsv(pathCsv));
    Pais pais = new Pais("Argentina");

    Hecho hecho1 = new Hecho("Pepita", "Pe", new Categoria("Incendios"), new Lugar(-20.5,50, pais), LocalDate.of(2021, 4,5), LocalDate.of(2021, 4,5), CargaOrigen.CARGA_DATASET);
    Hecho hecho2 = new Hecho("Pepito", "Pe", new Categoria("Terremoto"), new Lugar(2,3, new Pais("Chile")), LocalDate.of(2000, 4,5), LocalDate.of(2000, 4,5), CargaOrigen.CARGA_DATASET);

    @Test
    @DisplayName("El criterio Fecha funciona correctamente")
    public void criterioSegunFecha() {
        CriterioSegunFecha criterio = new CriterioSegunFecha(LocalDate.of(2020, 1, 1), LocalDate.of(2022, 12, 31));

        assertTrue(criterio.cumpleConElCriterio(hecho1));
        assertFalse(criterio.cumpleConElCriterio(hecho2));
    }

    @Test
    @DisplayName("El criterio Categoria funciona correctamente")
    public void criterioSegunCategoria() {
        CriterioSegunCategoria criterio = new CriterioSegunCategoria(new Categoria("Incendios"));

        assertTrue(criterio.cumpleConElCriterio(hecho1));
        assertFalse(criterio.cumpleConElCriterio(hecho2));
    }

    @Test
    @DisplayName("El criterio Lugar funciona correctamente")
    public void criterioSegunLugar() {
        CriterioSegunLugar criterio = new CriterioSegunLugar(new Lugar(-20.5, 50, pais));

        assertTrue(criterio.cumpleConElCriterio(hecho1));
        assertFalse(criterio.cumpleConElCriterio(hecho2));
    }
}
