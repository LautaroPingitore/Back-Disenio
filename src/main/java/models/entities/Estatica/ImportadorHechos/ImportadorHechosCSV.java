package models.entities.Estatica.ImportadorHechos;

import com.opencsv.CSVReader;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Coordenadas;
import models.entities.Estatica.HechoEstatica;
import models.entities.Commons.Utils.ParseFecha;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ImportadorHechosCSV implements AdapterImportadorDeHechos {
    @Override
    public List<HechoEstatica> importarHechos(String path) {
        List<HechoEstatica> hechosCsv = new ArrayList<>();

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
                var categoria = new Categoria(nombreCategoria);

                Double latitud = Double.parseDouble(datos[3]);
                Double longitud = Double.parseDouble(datos[4]);
                var coordenadas = new Coordenadas(latitud, longitud);

                Date fechaAcontecimiento = ParseFecha.parseFecha(datos[5]);

                CargaOrigen cargaOrigen = CargaOrigen.ESTATICA;


                HechoEstatica hecho = new HechoEstatica(
                        titulo,
                        descripcion,
                        categoria,
                        coordenadas,
                        fechaAcontecimiento,
                        new Date(),
                        cargaOrigen
                );

                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return hechosCsv;
    }
}