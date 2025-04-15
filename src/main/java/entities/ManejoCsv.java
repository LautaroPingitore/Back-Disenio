package entities;

import com.opencsv.CSVReader;
import lombok.Getter;

import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
public class ManejoCsv {
    private List<Categoria> categoriasExistentes;
    public ManejoCsv() {
        categoriasExistentes = new ArrayList<>();
    }

    public List<Hecho> importarCsv(String path) {
        List<Hecho> hechosCsv = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext();

            while ((datos = reader.readNext()) != null) {
                String titulo = datos[0];
                String descripcion = datos[1];
                String nombreCategoria = datos[2];

                Categoria categoria = asignarCategoria(nombreCategoria);

                double latitud = Double.parseDouble(datos[3]);
                double longitud = Double.parseDouble(datos[4]);
                // TODO: Eliminar el new Pais cuando se arregle la clase Pais
                Lugar lugar = new Lugar(latitud, longitud, new Pais(""));

                String[] listDate = datos[5].split("/");
                Integer anio = Integer.parseInt(listDate[2]);
                Integer mes = Integer.parseInt(listDate[1]);
                Integer dia = Integer.parseInt(listDate[0]);

                //LocalDate fechaAcontecimiento = new LocalDate(anio, mes, dia);
                LocalDate fechaAcontecimiento = LocalDate.of(anio, mes, dia);
                LocalDate fechaCarga = LocalDate.now();
                CargaOrigen cargaOrigen = CargaOrigen.CARGA_DATASET;

                Hecho hecho = new Hecho(titulo, descripcion, categoria, lugar, fechaAcontecimiento, fechaCarga, cargaOrigen);
                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return hechosCsv;
    }

    public Categoria asignarCategoria(String nombreCategoria) {
        Categoria categoria = categoriasExistentes.stream().
                filter(c -> c.getNombreCategoria().equals(nombreCategoria)).
                findFirst().orElse(null);

        if(categoria == null) {
            categoria = new Categoria(nombreCategoria);
            categoriasExistentes.add(categoria);
            return categoria;
        } else {
            return categoria;
        }
    }
}
