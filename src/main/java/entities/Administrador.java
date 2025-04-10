package entities;

import java.time.LocalDate;
import java.util.*;
import java.io.*;

public class Administrador {
    private String nombre;

    // Tal vez en un futuro se tenga que modificar
    private void crearCollecion(List<Hecho> hechos, String nombre, String descripcion) {
        Coleccion coleccion = new Coleccion(hechos, nombre, descripcion);
        // Sube a la lista de todas las colecciones
    }

    private void importarHechos(String path) {
        List<Hecho> hechosCsv = new ArrayList<Hecho>();

        try(BufferedReader br = new BufferedReader(new FileReader(path))) {
            String linea;
            br.readLine(); // Saltea la primera linea

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\t");

                String titulo = datos[0];
                String descripcion = datos[1];
                String contenido = datos[2];

                Integer latitud = Integer.parseInt(datos[3]);
                Integer longitud = Integer.parseInt(datos[4]);
                Lugar lugar = new Lugar(latitud, longitud);

                Date fechaAcontecimiento  = new Date(Long.parseLong(datos[5]));
                Date fechaCarga = java.sql.Date.valueOf(LocalDate.now());
                Origen origen = Origen.cargaDataSet;

                Hecho hecho = new Hecho(titulo, descripcion, contenido, lugar, fechaAcontecimiento, fechaCarga, origen);
                hechosCsv.add(hecho);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void manejarSolicitudEliminacion(Hecho hecho) {
        Scanner scanner = new Scanner(System.in);
        List<SolicitudEliminacion> solicitudes = hecho.solicitudesEliminacion();
        for (SolicitudEliminacion solicitud : solicitudes) {
            System.out.println(solicitud.justificacion());
            System.out.println("Desea eliminar el Hecho?");
            boolean eliminar = scanner.nextBoolean();
            if (eliminar) {
                // elimina de la coleccion y de listas publicas
                // pero no elimina el objeto en si de la base de datos
                // (puede usar variable en hecho llamada eliminado)
            } else {
                // borra la solicitud del hecho y se mantiene el hecho sin ser eliminado
            }
        }
    }
}
