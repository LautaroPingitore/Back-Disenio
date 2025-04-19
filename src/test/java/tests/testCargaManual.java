package tests;

import entities.*;
import entities.utils.ParseFecha;

import java.time.LocalDate;
import java.util.List;

public class testCargaManual {
    Hecho hecho1 = new Hecho("Caída de aeronave impacta en Olavarría", "Grave caída de aeronave ocurrió en las inmediaciones de Olavarría, Buenos Aires. El incidente provocó pánico entre los residentes locales. Voluntarios de diversas organizaciones se han sumado a las tareas de auxilio.", "Caída de aeronave", new Lugar(-36.868375, -60.343297), ParseFecha.parseFecha("29/11/2001"),  CargaOrigen.CARGA_MANUAL);
    Hecho hecho2 = new Hecho("Serio incidente: Accidente con maquinaria industrial en Chos Malal, Neuquén"," Un grave accidente con maquinaria industrial se registró en Chos Malal, Neuquén. El incidente dejó a varios sectores sin comunicación. Voluntarios de diversas organizaciones se han sumado a las tareas de auxilio.","Accidente con maquinaria industrial",new Lugar(-37.345571,-70.241485), ParseFecha.parseFecha("16/08/2001"),  CargaOrigen.CARGA_MANUAL);
    Hecho hecho3 = new Hecho("Caída de aeronave impacta en Venado Tuerto, Santa Fe", "Grave caída de aeronave ocurrió en las inmediaciones de Venado Tuerto, Santa Fe. El incidente destruyó viviendas y dejó a familias evacuadas. Autoridades nacionales se han puesto a disposición para brindar asistencia.", "Caída de aeronave", new Lugar(-33.768051, -61.921032), ParseFecha.parseFecha("08/08/2008"), CargaOrigen.CARGA_MANUAL);
    Hecho hecho4 = new Hecho("Accidente en paso a nivel deja múltiples daños en Pehuajó, Buenos Aires", "Grave accidente en paso a nivel ocurrió en las inmediaciones de Pehuajó, Buenos Aires. El incidente generó preocupación entre las autoridades provinciales. El Ministerio de Desarrollo", "Accidente en paso a nivel", new Lugar(-35.855811, -61.940589), ParseFecha.parseFecha("27/01/2020"), CargaOrigen.CARGA_MANUAL);
    Hecho hecho5 = new Hecho("Devastador Derrumbe en obra en construcción afecta a Presidencia Roque Sáenz Peña", "Un grave derrumbe en obra en construcción se registró en Presidencia Roque Sáenz Peña, Chaco. El incidente generó preocupación entre las autoridades provinciales. El intendente local se ha trasladado al lugar para supervisar las operaciones.", "Derrumbe en obra en construcción", new Lugar(-26.780008, -60.458782), ParseFecha.parseFecha("04/06/2016"), CargaOrigen.CARGA_MANUAL);

    Administrador admin = new Administrador("Pepe");
    Coleccion coleccion = admin.crearCollecion(List.of(hecho1, hecho2, hecho3, hecho4, hecho5), "Colección prueba", "Esto es una prueba");

}