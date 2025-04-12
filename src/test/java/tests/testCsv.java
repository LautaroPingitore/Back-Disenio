package tests;

import entities.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testCsv {
    String pathCsv = "desastres_tecnologicos_argentina.csv";
    Administrador admin = new Administrador("Pepita");
    List<Hecho> listaHechos = new ArrayList<Hecho>(admin.importarHechos(pathCsv));

    @Test
    @DisplayName("El hecho se importa correctamente")
    public void seImportaCorrectante() {
        Hecho hecho = listaHechos.get(0);

        assertEquals("Chivilcoy en alerta por Emanación de gas tóxico", hecho.getTitulo());
        assertEquals("Emanación de gas tóxico", hecho.getCategoria().getNombreCategoria());
        assertEquals(-60.035774, hecho.getLugar().getLongitud());
        assertEquals(LocalDate.of(2022, 6,7), hecho.getFechaAcontecimiento());
    }

    @Test
    @DisplayName("Se importan todos los hechos")
    public void seImportanTodosLosHechos() {
        assertEquals(15,listaHechos.size());
    }
}
