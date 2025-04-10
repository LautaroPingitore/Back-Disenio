package entities;

import java.time.LocalDate;
import com.opencsv.CSVReader;
import java.util.*;
import java.io.*;

public class Administrador {
    private String nombre;

    public Administrador(String nombre) {
        this.nombre = nombre;
    }

    // Tal vez en un futuro se tenga que modificar
    private void crearCollecion(List<Hecho> hechos, String nombre, String descripcion) {
        Coleccion coleccion = new Coleccion(hechos, nombre, descripcion);
        // Sube a la lista de todas las colecciones
        //TODO: Terminar funcion de crearColeccion
    }

    public List<Hecho> importarHechos(String path) {
        List<Hecho> hechosCsv = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext(); // Salta el encabezado

            while ((datos = reader.readNext()) != null) {
                String titulo = datos[0];
                String descripcion = datos[1];
                String contenido = datos[2];

                double latitud = Double.parseDouble(datos[3]);
                double longitud = Double.parseDouble(datos[4]);
                Lugar lugar = new Lugar(latitud, longitud);

                String[] listDate = datos[5].split("/");
                Integer anio = Integer.parseInt(listDate[2]);
                Integer mes = Integer.parseInt(listDate[1]);
                Integer dia = Integer.parseInt(listDate[0]);

                Date fechaAcontecimiento = new Date(anio, mes, dia);
                Date fechaCarga = java.sql.Date.valueOf(LocalDate.now());
                Origen origen = Origen.cargaDataSet;

                Hecho hecho = new Hecho(titulo, descripcion, contenido, lugar, fechaAcontecimiento, fechaCarga, origen);
                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return hechosCsv;
    }

    private void manejarSolicitudEliminacion(Hecho hecho) {
        Scanner scanner = new Scanner(System.in);
        List<SolicitudEliminacion> solicitudes = hecho.solicitudesEliminacion();
        for (SolicitudEliminacion solicitud : solicitudes) {
            System.out.println(solicitud.justificacion());
            System.out.println("Desea eliminar el Hecho?");
            boolean eliminar = scanner.nextBoolean();
            if (eliminar) {
                // TODO: manejarSolicitudEliminacion
                // elimina de la coleccion y de listas publicas
                // pero no elimina el objeto en si de la base de datos
                // (puede usar variable en hecho llamada eliminado)
            } else {
                // borra la solicitud del hecho y se mantiene el hecho sin ser eliminado
            }
        }
    }
}
