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


    public Coleccion crearCollecion(List<Hecho> hechos, String nombre, String descripcion) {
        return new Coleccion(hechos, nombre, descripcion);
        // Sube a la lista de todas las colecciones
    }

    public List<Hecho> importarHechos(ManejoCsv manejoCsv, String path) {
        return manejoCsv.importarCsv(path);
    }
    
    public void manejarSolicitudEliminacion(Hecho hecho, Boolean eliminarHecho, int indexActualizar) {
        SolicitudEliminacion solicitud = hecho.getSolicitudesEliminacion().get(indexActualizar);
        if (eliminarHecho) {
            hecho.eliminarHecho();
            solicitud.cambiarEstado(EstadoSolicitud.APROBADA);
        } else {
            hecho.eliminarSolicitudEliminacion(solicitud);
        }
    }
}