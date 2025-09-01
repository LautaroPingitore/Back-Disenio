package estatica.models.entities.ImportadorHechos;

import com.opencsv.CSVReader;
import estatica.models.dto.ResultadoImportacionDTO;
import estatica.models.dto.SetsImportDTO;
import estatica.models.entities.CategoriaE;
import estatica.models.entities.HechoEstatica;
import estatica.models.entities.LugarE;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import utils.ParseFecha;

import java.io.FileReader;
import java.util.*;

public class ImportadorHechosCSV implements AdapterImportadorDeHechos {

    @Override
    public ResultadoImportacionDTO importarHechos(String path, SetsImportDTO sets) {
        List<HechoEstatica> hechosCsv = new ArrayList<>();
        List<CategoriaE> categoriasCsv = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext();

            while ((datos = reader.readNext()) != null) {
                if(datos.length != 6) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Datos mal enviados, no se importan los hechos"
                    );
                }
                
                String titulo = datos[0];
                if(sets.getNombresHechos().contains(titulo)) {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Ya existe un hecho con el nombre " + titulo + ", no se importan los hechos"
                    );
                }

                String descripcion = datos[1];

                String nombreCategoria = datos[2];
                CategoriaE categoria = sets.getCategorias().get(nombreCategoria);
                if(categoria == null) {
                    categoria = new CategoriaE();
                    categoria.setNombre(nombreCategoria);
                    categoriasCsv.add(categoria);
                }

                Double latitud = Double.parseDouble(datos[3]);
                Double longitud = Double.parseDouble(datos[4]);

                LugarE lugar = new LugarE();

                // Pedido a api externa para obtener la ciuad y esas cosas en base a las coordenadas

                Date fechaAcontecimiento = ParseFecha.parseFecha(datos[5]);

                HechoEstatica hecho = new HechoEstatica(
                        titulo,
                        descripcion,
                        categoria,
                        lugar,
                        fechaAcontecimiento
                );

                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return new ResultadoImportacionDTO(hechosCsv, categoriasCsv);
    }
}