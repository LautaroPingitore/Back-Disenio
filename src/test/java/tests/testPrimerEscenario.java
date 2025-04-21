package tests;

import entities.*;
import entities.Criterios.CriterioDePertenencia;
import entities.Criterios.CriterioSegunFecha;
import entities.utils.ParseFecha;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class testPrimerEscenario {
    // carga manual de hechos
    List<Hecho> hechos;
    Coleccion coleccion;

    @BeforeEach
    public void setUp() {
        hechos = new ArrayList<>();

        TituloHecho t1 = new TituloHecho("Caída de aeronave impacta en Olavarría");
        TituloHecho t2 = new TituloHecho("Serio incidente: Accidente con maquinaria industrial en Chos Malal, Neuquén");
        TituloHecho t3 = new TituloHecho("Caída de aeronave impacta en Venado Tuerto, Santa Fe");
        TituloHecho t4 = new TituloHecho("Accidente en paso a nivel deja múltiples daños en Pehuajó, Buenos Aires");
        TituloHecho t5 = new TituloHecho("Devastador Derrumbe en obra en construcción afecta a Presidencia Roque Sáenz Peña");

        Hecho hecho1 = new Hecho(t1, "Texto...", "Caída de aeronave", new Lugar(-36.868375, -60.343297), ParseFecha.parseFecha("29/11/2001"), CargaOrigen.CARGA_MANUAL);
        Hecho hecho2 = new Hecho(t2, "Texto...", "Accidente con maquinaria industrial", new Lugar(-37.345571, -70.241485), ParseFecha.parseFecha("16/08/2001"), CargaOrigen.CARGA_MANUAL);
        Hecho hecho3 = new Hecho(t3, "Texto...", "Caída de aeronave", new Lugar(-33.768051, -61.921032), ParseFecha.parseFecha("08/08/2008"), CargaOrigen.CARGA_MANUAL);
        Hecho hecho4 = new Hecho(t4, "Texto...", "Accidente en paso a nivel", new Lugar(-35.855811, -61.940589), ParseFecha.parseFecha("27/01/2020"), CargaOrigen.CARGA_MANUAL);
        Hecho hecho5 = new Hecho(t5, "Texto...", "Derrumbe en obra en construcción", new Lugar(-26.780008, -60.458782), ParseFecha.parseFecha("04/06/2016"), CargaOrigen.CARGA_MANUAL);

        hechos.add(hecho1);
        hechos.add(hecho2);
        hechos.add(hecho3);
        hechos.add(hecho4);
        hechos.add(hecho5);

        coleccion = new Coleccion(hechos, "Coleccion prueba", "Esto es una prueba");
    }
    //Administrador admin = new Administrador("Pepe");
    //Coleccion coleccion = admin.crearCollecion(List.of(hecho1, hecho2, hecho3, hecho4, hecho5), "Colección prueba", "Esto es una prueba");

    @Test
    @DisplayName("Se obtienen los hechos a partir de la coleccion")
    public void testObtenerHechosDesdeLaColeccion() { assert(coleccion.getHechos().size() == 5);}

    @Test
    @DisplayName("Hechos por criterio y categoria")
    public void testCriterioDeFechasYCategoria() {
        CriterioDePertenencia criterioFecha = new CriterioSegunFecha(ParseFecha.parseFecha("01/01/2000"), ParseFecha.parseFecha("01/01/2010"));
        List<CriterioDePertenencia> criterios = new ArrayList<>();
        criterios.add(criterioFecha);
        coleccion.setCriterios(criterios);

        List<Hecho> hechosFiltrados = coleccion.filtrarHechos();
        assert(hechosFiltrados.size() == 3);
//
//        assert(coleccion.getHechosDisponibles().contains(hechos.get(0)));
//        assert(coleccion.getHechosDisponibles().contains(hechos.get(1)));
//        assert(coleccion.getHechosDisponibles().contains(hechos.get(2)));
//
//        assert(!coleccion.getHechosDisponibles().contains(hechos.get(3)));
//        assert(!coleccion.getHechosDisponibles().contains(hechos.get(4)));
    }

}
