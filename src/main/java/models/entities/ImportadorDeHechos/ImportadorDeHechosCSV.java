package models.entities.ImportadorDeHechos;

import com.opencsv.CSVReader;
import entities.*;
import models.entities.CargaOrigen;
import models.entities.Hecho;
import models.entities.Lugar;
import models.entities.TituloHecho;
import models.entities.Utils.ParseFecha;

import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ImportadorDeHechosCSV implements AdapterImportadorDeHechos {
    @Override
    public List<Hecho> importarHechos(String path) {
        List<Hecho> hechosCsv = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext();

            while ((datos = reader.readNext()) != null) {
                if(datos.length != 6) {
                    throw new Exception("Datos invalidos");
                }
                
                String titulo = datos[0];
                TituloHecho tituloHecho = TituloHecho.obtenerTitulo(titulo);
                String descripcion = datos[1];
                String nombreCategoria = datos[2];

                double latitud = Double.parseDouble(datos[3]);
                double longitud = Double.parseDouble(datos[4]);
                Lugar lugar = new Lugar(latitud, longitud);

                LocalDate fechaAcontecimiento = ParseFecha.parseFecha(datos[5]);

                CargaOrigen cargaOrigen = CargaOrigen.CARGA_DATASET;

                Hecho hecho = new Hecho(tituloHecho, descripcion, nombreCategoria, lugar, fechaAcontecimiento, cargaOrigen);
                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return hechosCsv;
    }
}