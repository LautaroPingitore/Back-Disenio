package models.entities.Estatica.ImportadorHechos;

import com.opencsv.CSVReader;
import models.entities.Commons.CargaOrigen;
import models.entities.Hecho;
import models.entities.Commons.Lugar;
import models.entities.Commons.Utils.ParseFecha;

import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ImportadorHechosCSV implements AdapterImportadorDeHechos {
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
                
                String titulo = datos[0];;
                String descripcion = datos[1];
                String nombreCategoria = datos[2];

                double latitud = Double.parseDouble(datos[3]);
                double longitud = Double.parseDouble(datos[4]);
                Lugar lugar = new Lugar(latitud, longitud);

//                LocalDate fechaAcontecimiento = ParseFecha.parseFecha(datos[5]);
//
//                CargaOrigen cargaOrigen = CargaOrigen.CARGA_DATASET;

//                Hecho hecho = new Hecho.Builder(titulo, descripcion, nombreCategoria, lugar, fechaAcontecimiento, cargaOrigen);
//                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return hechosCsv;
    }
}