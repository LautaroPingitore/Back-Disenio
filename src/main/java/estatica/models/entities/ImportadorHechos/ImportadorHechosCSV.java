package estatica.models.entities.ImportadorHechos;

import com.opencsv.CSVReader;
import agregacion.models.entities.CargaOrigen;
import Z_deprecados.entities.Categoria;
import Z_deprecados.entities.Coordenadas;
import estatica.models.entities.HechoEstatica;
import utils.ParseFecha;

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