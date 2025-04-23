package entities;

import com.opencsv.CSVReader;
import entities.utils.ParseFecha;
import lombok.Getter;

import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
public class ManejoCsv {
    // TODO manejar posibles errores en la importacion (ej falta titulo)
    public static List<Hecho> importarCsv(String path) {
        List<Hecho> hechosCsv = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext();

            while ((datos = reader.readNext()) != null) {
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