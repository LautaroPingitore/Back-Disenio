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

    // Este metodo no haria nada, cuando el admin quiera crear una coleccion lo va a hacer con una vista, el controller
    // va a recibir la solicitud y lo va a instanciar pero no accediendo a este metodo (seria un paso mas)
//    private void crearCollecion(List<Hecho> hechos, String nombre, String descripcion) {
//        Coleccion coleccion = new Coleccion(hechos, nombre, descripcion);
//        //TODO: Terminar funcion de crearColeccion
//        // Sube a la lista de todas las colecciones
//    }

    // TODO pasar a una clase cargaCSV
    public List<Hecho> importarHechos(String path) {
        List<Hecho> hechosCsv = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext();

            while ((datos = reader.readNext()) != null) {
                String titulo = datos[0];
                String descripcion = datos[1];
                String nombreCategoria = datos[2];

                Categoria categoria = new Categoria(nombreCategoria);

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
                Origen origen = Origen.CARGA_DATASET;

                Hecho hecho = new Hecho(titulo, descripcion, categoria, lugar, fechaAcontecimiento, fechaCarga, origen);
                hechosCsv.add(hecho);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return hechosCsv;
    }


//    public void manejarSolicitudEliminacion(Hecho hecho) {
//        Scanner scanner = new Scanner(System.in);
//        List<SolicitudEliminacion> solicitudes = hecho.getSolicitudesEliminacion();
//        System.out.println(solicitudes.size());
//        for (int i=0; i < solicitudes.size(); i++) {
//            SolicitudEliminacion solicitud = solicitudes.get(i);
//            System.out.println(solicitud.getJustificacion());
//            boolean pusoRtaCorrecta = false;
//            do {
//                System.out.println("Desea eliminar el Hecho? (s/n/e)");
//                String rta = scanner.next();
//                if(rta.equals("s")) {
//                    hecho.eliminarHecho();
//                    System.out.println("Hecho Eliminado");
//                    return;
//                } else if (rta.equals("n")) {
//                    hecho.eliminarSolicitudEliminacion(solicitud);
//                    pusoRtaCorrecta = true;
//                    i--;
//                } else if (rta.equals("e")) {
//                    return;
//                } else {
//                    System.out.println("Seleccione una opcion válida");
//                }
//            } while(!pusoRtaCorrecta);
//        }
//    }
}