package tests;

import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.Criterios.CriterioDePertenencia;
import models.entities.Agregacion.Criterios.CriterioSegunCategoria;
import models.entities.Agregacion.Criterios.CriterioSegunFecha;
import models.entities.Agregacion.EstadoSolicitud;
import models.entities.Agregacion.SolicitudEliminacion;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Etiqueta;
import models.entities.Commons.Lugar;
import models.entities.Commons.Utils.ParseFecha;
import models.entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class testEscenarios {
//    // carga manual de hechos
//    List<Hecho> hechos;
//    Coleccion coleccion;
//
//    @BeforeEach
//    public void setUp() {
//        hechos = new ArrayList<>();
//
//        TituloHecho t1 = TituloHecho.obtenerTitulo("Caída de aeronave impacta en Olavarría");
//        TituloHecho t2 = TituloHecho.obtenerTitulo("Serio incidente: Accidente con maquinaria industrial en Chos Malal, Neuquén");
//        TituloHecho t3 = TituloHecho.obtenerTitulo("Caída de aeronave impacta en Venado Tuerto, Santa Fe");
//        TituloHecho t4 = TituloHecho.obtenerTitulo("Accidente en paso a nivel deja múltiples daños en Pehuajó, Buenos Aires");
//        TituloHecho t5 = TituloHecho.obtenerTitulo("Devastador Derrumbe en obra en construcción afecta a Presidencia Roque Sáenz Peña");
//
//        Hecho hecho1 = new Hecho(t1, "Texto...", "Caída de aeronave", new Lugar(-36.868375, -60.343297), ParseFecha.parseFecha("29/11/2001"), CargaOrigen.CARGA_MANUAL);
//        Hecho hecho2 = new Hecho(t2, "Texto...", "Accidente con maquinaria industrial", new Lugar(-37.345571, -70.241485), ParseFecha.parseFecha("16/08/2001"), CargaOrigen.CARGA_MANUAL);
//        Hecho hecho3 = new Hecho(t3, "Texto...", "Caída de aeronave", new Lugar(-33.768051, -61.921032), ParseFecha.parseFecha("08/08/2008"), CargaOrigen.CARGA_MANUAL);
//        Hecho hecho4 = new Hecho(t4, "Texto...", "Accidente en paso a nivel", new Lugar(-35.855811, -61.940589), ParseFecha.parseFecha("27/01/2020"), CargaOrigen.CARGA_MANUAL);
//        Hecho hecho5 = new Hecho(t5, "Texto...", "Derrumbe en obra en construcción", new Lugar(-26.780008, -60.458782), ParseFecha.parseFecha("04/06/2016"), CargaOrigen.CARGA_MANUAL);
//
//        hechos.add(hecho1);
//        hechos.add(hecho2);
//        hechos.add(hecho3);
//        hechos.add(hecho4);
//        hechos.add(hecho5);
//
//        coleccion = new Coleccion(hechos, "Coleccion prueba", "Esto es una prueba");
//    }
//
//    @Test
//    @DisplayName("Se obtienen los hechos a partir de la coleccion")
//    public void testObtenerHechosDesdeLaColeccion() { assert(coleccion.getHechos().size() == 5);}
//
//    @Test
//    @DisplayName("Hechos que cumplen criterio de fecha y categoria")
//    public void testCriterioDeFechasYCategoria() {
//        CriterioDePertenencia criterioFecha = new CriterioSegunFecha(ParseFecha.parseFecha("01/01/2000"), ParseFecha.parseFecha("01/01/2010"));
//        List<CriterioDePertenencia> criterios = new ArrayList<>();
//
//        // se verifica que queden los hechos que cumplen los criterios
//        // POR FECHA:
//        criterios.add(criterioFecha);
//        coleccion.setCriterios(criterios);
//
//        coleccion.refactorizarHechosQueCumplenCriterios();
//        assert(coleccion.getHechos().size() == 3);
//        assert(coleccion.getHechos().contains(hechos.get(0)));
//        assert(coleccion.getHechos().contains(hechos.get(1)));
//        assert(coleccion.getHechos().contains(hechos.get(2)));
//        assert(!coleccion.getHechos().contains(hechos.get(3)));
//        assert(!coleccion.getHechos().contains(hechos.get(4)));
//
//        // POR FECHA Y CATEGORIA
//        CriterioDePertenencia criterioCategoria = new CriterioSegunCategoria(Categoria.obtenerCategoria("Caída de aeronave"));
//
//        coleccion.agregarCriterio(criterioCategoria);
//        coleccion.refactorizarHechosQueCumplenCriterios();
//
//        assert(coleccion.getHechos().size() == 2);
//        assert(coleccion.getHechos().contains(hechos.get(0)));
//        assert(!coleccion.getHechos().contains(hechos.get(1)));
//        assert(coleccion.getHechos().contains(hechos.get(2)));
//    }
//
//    @Test
//    @DisplayName("Filtros del Visualizador")
//    public void testFiltrosDelVisualizador() {
//        FiltroHecho filtro1 = new FiltroPorCategoria(Categoria.obtenerCategoria("Caída de aeronave"));
//        FiltroHecho filtro2 = new FiltroPorTitulo(TituloHecho.obtenerTitulo("un titulo"));
//
//
//        List <FiltroHecho> filtros = new ArrayList<>();
//        filtros.add(filtro1);
//        filtros.add(filtro2);
//
//         // haceme un allmatch de los filtros
//
//        // TODO esta mal el test por la nueva implementacion
//       // assert(coleccion.filtrarHechos(filtros).isEmpty());
//
//
//    }
//
//    @Test
//    @DisplayName("Etiquetas")
//    public void testEtiquetas() {
//        Etiqueta etiqueta1 = new Etiqueta("Olavarría");
//        Etiqueta etiqueta2 = new Etiqueta("Grave");
//        hechos.get(0).agregarEtiqueta(etiqueta1);
//        hechos.get(0).agregarEtiqueta(etiqueta2);
//
//        assert(hechos.get(0).getEtiquetas().size() == 2);
//    }
//
//    @Test
//    @DisplayName("Solicitud de Eliminacion")
//    public void testSolicitudesDeEliminacion() throws IllegalAccessException {
//        List<SolicitudEliminacion> solicitudes = hechos.get(0).getSolicitudesEliminacion();
//
//        SolicitudEliminacion.crearSolicitud(hechos.get(0), "En un rincón olvidado del mundo, un árbol milenario guardaba secretos de épocas antiguas. Cada hoja narraba historias de héroes, de batallas épicas y de amores prohibidos. Una brisa susurraba entre las ramas, llevando mensajes ocultos a quien supiera escuchar. Los aldeanos temían acercarse, pero algunos valientes intentaron descifrar el misterio. Cuentan que, al anochecer, el árbol iluminaba el bosque con una luz tenue y mágica, protegiendo el saber de generaciones pasadas.");
//        solicitudes.get(0).manejarSolicitud(false);
//
//        assert(solicitudes.isEmpty());
//
//        SolicitudEliminacion.crearSolicitud(hechos.get(0), "XD");
//        SolicitudEliminacion solicitud2 = solicitudes.get(0);
//        solicitudes.get(0).manejarSolicitud(true);
//
//        assertEquals(1, solicitudes.size());
//        assertEquals(EstadoSolicitud.APROBADA, solicitud2.getEstado());
//
//        assertThrowsExactly(
//                IllegalArgumentException.class,
//                () -> coleccion.agregarHecho(hechos.get(0))
//        );
//
//    }
//
//
}