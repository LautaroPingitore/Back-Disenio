package tests;

import models.entities.Categoria;
import models.entities.Hecho;
import models.entities.ImportadorDeHechos.ImportadorDeHechosCSV;
import models.entities.TituloHecho;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testEscenarioCsv {
    String pathCsv = "desastres_tecnologicos_argentina.csv";
    ImportadorDeHechosCSV importadorDeHechosCSV = new ImportadorDeHechosCSV();
    List<Hecho> listaHechos = new ArrayList<Hecho>(importadorDeHechosCSV.importarHechos(pathCsv));

    @Test
    @DisplayName("El hecho se importa correctamente")
    public void seImportaCorrectante() {
        Hecho hecho = listaHechos.get(0);
        TituloHecho t1 = TituloHecho.obtenerTitulo("Chivilcoy en alerta por Emanación de gas tóxico");
        Categoria c1 = Categoria.obtenerCategoria("Emanación de gas tóxico");

        assertEquals(t1, hecho.getTitulo());
        assertEquals(c1, hecho.getCategoria());
        assertEquals(-60.035774, hecho.getLugar().getLongitud());
        assertEquals(LocalDate.of(2022, 6,7), hecho.getFechaAcontecimiento());
    }

    @Test
    @DisplayName("Se importan todos los hechos")
    public void seImportanTodosLosHechos() {
        assertEquals(15,listaHechos.size());
    }
}
