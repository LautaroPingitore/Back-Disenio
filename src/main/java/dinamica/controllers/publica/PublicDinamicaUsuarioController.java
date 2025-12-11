package dinamica.controllers.publica;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.UnauthorizedException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.LogUsuarioInputDTO;
import dinamica.models.dto.input.RefreshTokenDTO;
import jakarta.validation.Valid;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaUsuarioService;

import java.util.List;
import java.util.concurrent.TimeUnit;


@RestController
@RequestMapping("/din")
public class PublicDinamicaUsuarioController {
    private IDinamicaUsuarioService usuarioService;

    public PublicDinamicaUsuarioController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void inicializarDatos() throws InterruptedException {
        // Chequeo de inicialización
        if(!usuarioService.existeUsuario("lautaro")) {

            // 1. Crear Usuarios
            List<SignUsuarioInputDTO> usuarios = List.of(
                    new SignUsuarioInputDTO("lautaro", "lautaro@example.com", "Prueba123!", "15/03/2001"),
                    new SignUsuarioInputDTO("santino", "santino@example.com", "Prueba123!", "22/07/2002"),
                    new SignUsuarioInputDTO("fran", "fran@example.com", "Prueba123!", "10/11/2000"),
                    new SignUsuarioInputDTO("luka", "luka@example.com", "Prueba123!", "05/01/2003"),
                    new SignUsuarioInputDTO("juancruz", "juancruz@example.com", "Prueba123!", "30/09/1999"),
                    new SignUsuarioInputDTO("mariana", "mariana@example.com", "Prueba123!", "12/04/1998"),
                    new SignUsuarioInputDTO("sofia", "sofia@example.com", "Prueba123!", "03/08/2001"),
                    new SignUsuarioInputDTO("mateo", "mateo@example.com", "Prueba123!", "27/12/2000"),
                    new SignUsuarioInputDTO("agustin", "agustin@example.com", "Prueba123!", "14/02/1997"),
                    new SignUsuarioInputDTO("valentina", "valentina@example.com", "Prueba123!", "09/09/2002")
            );

            this.crearVariosUsuarios(usuarios);
            usuarioService.hacerAdmin(1L);

            // 2. Importar Hechos desde el JSON
            try {
                // A. Definimos el JSON en un Text Block (Java 15+)
                String jsonHechos = """
                    [
                      {
                        "titulo": "Fuerte granizada en la zona de Chilecito",
                        "descripcion": "Reporte ciudadano sobre caída de granizo afectando techos y cultivos.",
                        "categoria": "Precipitación de granizo",
                        "lugar": { "latitud": -29.19831, "longitud": -67.533537, "localidad": "Chilecito", "ciudad": "Chilecito", "provincia": "La Rioja" },
                        "fecha": "09/10/2020",
                        "idUsuario": 5,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h1/400/300", "descripcion": "Granizo en el patio" } ]
                      },
                      {
                        "titulo": "Precipitación de granizo reportada en Chilecito",
                        "descripcion": "Daños materiales visibles tras la tormenta de hielo.",
                        "categoria": "Precipitación de granizo",
                        "lugar": { "latitud": -29.19831, "longitud": -67.533537, "localidad": "Chilecito", "ciudad": "Chilecito", "provincia": "La Rioja" },
                        "fecha": "09/10/2020",
                        "idUsuario": 2,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Derrumbe de rocas en cerro de Bariloche",
                        "descripcion": "Bloqueo parcial de caminos debido al desprendimiento.",
                        "categoria": "Derrumbe de cerro",
                        "lugar": { "latitud": -41.161771, "longitud": -71.334277, "localidad": "San Carlos de Bariloche", "ciudad": "San Carlos de Bariloche", "provincia": "Río Negro" },
                        "fecha": "03/08/2019",
                        "idUsuario": 8,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h3a/400/300", "descripcion": "Rocas en la ruta" },
                            { "url": "https://picsum.photos/seed/h3b/400/300", "descripcion": "Equipos trabajando" }
                        ]
                      },
                      {
                        "titulo": "Deslizamiento de tierra y cerro en Bariloche",
                        "descripcion": "Situación peligrosa para los turistas en la zona del cerro.",
                        "categoria": "Derrumbe de cerro",
                        "lugar": { "latitud": -41.161771, "longitud": -71.334277, "localidad": "San Carlos de Bariloche", "ciudad": "San Carlos de Bariloche", "provincia": "Río Negro" },
                        "fecha": "03/08/2019",
                        "idUsuario": 1,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Ola de calor extremo en Palpalá",
                        "descripcion": "Temperaturas récord causan problemas en la red eléctrica.",
                        "categoria": "Calor extremo",
                        "lugar": { "latitud": -24.231944, "longitud": -65.20929, "localidad": "Palpalá", "ciudad": "Palpalá", "provincia": "Jujuy" },
                        "fecha": "10/09/2006",
                        "idUsuario": 9,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Calor extremo afecta a vecinos de Palpalá",
                        "descripcion": "Se solicita asistencia hídrica para los barrios periféricos.",
                        "categoria": "Calor extremo",
                        "lugar": { "latitud": -24.231944, "longitud": -65.20929, "localidad": "Palpalá", "ciudad": "Palpalá", "provincia": "Jujuy" },
                        "fecha": "10/09/2006",
                        "idUsuario": 3,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h6/400/300", "descripcion": "Termómetro marcando 45 grados" } ]
                      },
                      {
                        "titulo": "Inundación severa por lluvias en 25 de Mayo",
                        "descripcion": "Calles anegadas impiden el tránsito vehicular.",
                        "categoria": "Inundación por lluvias intensas",
                        "lugar": { "latitud": -35.397014, "longitud": -60.174991, "localidad": "25 de Mayo", "ciudad": "25 de Mayo", "provincia": "Buenos Aires" },
                        "fecha": "05/08/2013",
                        "idUsuario": 7,
                        "publicadoAnonimo": true,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h7a/400/300", "descripcion": "Calle principal inundada" },
                            { "url": "https://picsum.photos/seed/h7b/400/300", "descripcion": "Auto atrapado" },
                            { "url": "https://picsum.photos/seed/h7c/400/300", "descripcion": "Vecinos ayudando" }
                        ]
                      },
                      {
                        "titulo": "Lluvias intensas causan inundación en 25 de Mayo",
                        "descripcion": "El agua ha ingresado a varios domicilios particulares.",
                        "categoria": "Inundación por lluvias intensas",
                        "lugar": { "latitud": -35.397014, "longitud": -60.174991, "localidad": "25 de Mayo", "ciudad": "25 de Mayo", "provincia": "Buenos Aires" },
                        "fecha": "05/08/2013",
                        "idUsuario": 4,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Gran anegamiento masivo en General Roca",
                        "descripcion": "Sistemas de drenaje colapsados en el centro.",
                        "categoria": "Anegamiento masivo",
                        "lugar": { "latitud": -39.077095, "longitud": -67.628701, "localidad": "General Roca", "ciudad": "General Roca", "provincia": "Río Negro" },
                        "fecha": "03/07/2013",
                        "idUsuario": 10,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h9/400/300", "descripcion": "Plaza central bajo agua" } ]
                      },
                      {
                        "titulo": "Anegamiento masivo afecta General Roca",
                        "descripcion": "Imposible circular por la zona norte de la ciudad.",
                        "categoria": "Anegamiento masivo",
                        "lugar": { "latitud": -39.077095, "longitud": -67.628701, "localidad": "General Roca", "ciudad": "General Roca", "provincia": "Río Negro" },
                        "fecha": "03/07/2013",
                        "idUsuario": 6,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Lluvia torrencial azota Realicó",
                        "descripcion": "Visibilidad nula en rutas de acceso.",
                        "categoria": "Lluvia torrencial",
                        "lugar": { "latitud": -35.081124, "longitud": -64.22791, "localidad": "Realicó", "ciudad": "Realicó", "provincia": "La Pampa" },
                        "fecha": "05/03/2000",
                        "idUsuario": 2,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h11/400/300", "descripcion": "Tormenta eléctrica" } ]
                      },
                      {
                        "titulo": "Fuerte lluvia torrencial en zona de Realicó",
                        "descripcion": "Se recomienda no salir de los hogares.",
                        "categoria": "Lluvia torrencial",
                        "lugar": { "latitud": -35.081124, "longitud": -64.22791, "localidad": "Realicó", "ciudad": "Realicó", "provincia": "La Pampa" },
                        "fecha": "05/03/2000",
                        "idUsuario": 8,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Caída de granizo de gran tamaño en Guaymallén",
                        "descripcion": "Piedras de hielo del tamaño de pelotas de tenis.",
                        "categoria": "Granizo de gran tamaño",
                        "lugar": { "latitud": -32.915019, "longitud": -68.75387, "localidad": "Guaymallén", "ciudad": "Mendoza", "provincia": "Mendoza" },
                        "fecha": "04/12/2016",
                        "idUsuario": 3,
                        "publicadoAnonimo": true,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h13a/400/300", "descripcion": "Granizo comparado con moneda" },
                            { "url": "https://picsum.photos/seed/h13b/400/300", "descripcion": "Parabrisas roto" }
                        ]
                      },
                      {
                        "titulo": "Daños por granizo de gran tamaño en Guaymallén",
                        "descripcion": "Viñedos afectados severamente por la tormenta.",
                        "categoria": "Granizo de gran tamaño",
                        "lugar": { "latitud": -32.915019, "longitud": -68.75387, "localidad": "Guaymallén", "ciudad": "Mendoza", "provincia": "Mendoza" },
                        "fecha": "04/12/2016",
                        "idUsuario": 1,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Vientos huracanados en San Salvador de Jujuy",
                        "descripcion": "Árboles caídos y voladura de techos.",
                        "categoria": "Vientos huracanados",
                        "lugar": { "latitud": -24.19794, "longitud": -65.266033, "localidad": "San Salvador de Jujuy", "ciudad": "San Salvador de Jujuy", "provincia": "Jujuy" },
                        "fecha": "06/04/2012",
                        "idUsuario": 5,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h15/400/300", "descripcion": "Árbol caído sobre auto" },
                            { "url": "https://picsum.photos/seed/h15b/400/300", "descripcion": "Cartel publicitario caído" },
                            { "url": "https://picsum.photos/seed/h15c/400/300", "descripcion": "Bomberos trabajando" },
                            { "url": "https://picsum.photos/seed/h15d/400/300", "descripcion": "Calle cortada" }
                        ]
                      },
                      {
                        "titulo": "Alerta por vientos huracanados en Jujuy capital",
                        "descripcion": "Cortes de luz generalizados por cables cortados.",
                        "categoria": "Vientos huracanados",
                        "lugar": { "latitud": -24.19794, "longitud": -65.266033, "localidad": "San Salvador de Jujuy", "ciudad": "San Salvador de Jujuy", "provincia": "Jujuy" },
                        "fecha": "06/04/2012",
                        "idUsuario": 9,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Crisis hídrica afecta a Merlo",
                        "descripcion": "Falta de suministro de agua potable en toda la localidad.",
                        "categoria": "Crisis hídrica",
                        "lugar": { "latitud": -32.329726, "longitud": -65.037938, "localidad": "Merlo", "ciudad": "Merlo", "provincia": "San Luis" },
                        "fecha": "05/11/2013",
                        "idUsuario": 4,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h17/400/300", "descripcion": "Canilla sin agua" } ]
                      },
                      {
                        "titulo": "Problemas de crisis hídrica en Merlo",
                        "descripcion": "Vecinos reclaman camiones cisterna urgentes.",
                        "categoria": "Crisis hídrica",
                        "lugar": { "latitud": -32.329726, "longitud": -65.037938, "localidad": "Merlo", "ciudad": "Merlo", "provincia": "San Luis" },
                        "fecha": "05/11/2013",
                        "idUsuario": 7,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Fenómeno meteorológico con granizo en Salta",
                        "descripcion": "Tormenta repentina sorprende a los ciudadanos.",
                        "categoria": "Fenómeno meteorológico con granizo",
                        "lugar": { "latitud": -24.77728, "longitud": -65.402076, "localidad": "Salta", "ciudad": "Salta", "provincia": "Salta" },
                        "fecha": "02/03/2024",
                        "idUsuario": 2,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h19a/400/300", "descripcion": "Cielo oscuro" },
                            { "url": "https://picsum.photos/seed/h19b/400/300", "descripcion": "Granizo en vereda" }
                        ]
                      },
                      {
                        "titulo": "Reporte de fenómeno con granizo en ciudad de Salta",
                        "descripcion": "Precaución al circular por avenidas principales.",
                        "categoria": "Fenómeno meteorológico con granizo",
                        "lugar": { "latitud": -24.77728, "longitud": -65.402076, "localidad": "Salta", "ciudad": "Salta", "provincia": "Salta" },
                        "fecha": "02/03/2024",
                        "idUsuario": 6,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Bache peligroso en Avenida Pellegrini",
                        "descripcion": "Un pozo de gran profundidad ha causado roturas de neumáticos.",
                        "categoria": "Infraestructura",
                        "lugar": { "latitud": -32.9595, "longitud": -60.6393, "localidad": "Rosario", "ciudad": "Rosario", "provincia": "Santa Fe" },
                        "fecha": "15/05/2025",
                        "idUsuario": 1,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h21/400/300", "descripcion": "Foto del bache" } ]
                      },
                      {
                        "titulo": "Semáforos fuera de servicio en el centro",
                        "descripcion": "Caos vehicular en la intersección de Corrientes y Córdoba.",
                        "categoria": "Tránsito",
                        "lugar": { "latitud": -32.9475, "longitud": -60.6301, "localidad": "Rosario", "ciudad": "Rosario", "provincia": "Santa Fe" },
                        "fecha": "20/05/2025",
                        "idUsuario": 3,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Basura acumulada en Barrio Martin",
                        "descripcion": "Contenedores desbordados desde hace tres días.",
                        "categoria": "Higiene Urbana",
                        "lugar": { "latitud": -32.9550, "longitud": -60.6250, "localidad": "Rosario", "ciudad": "Rosario", "provincia": "Santa Fe" },
                        "fecha": "22/05/2025",
                        "idUsuario": 8,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h23a/400/300", "descripcion": "Basura en vereda" },
                            { "url": "https://picsum.photos/seed/h23b/400/300", "descripcion": "Contenedor roto" }
                        ]
                      },
                      {
                        "titulo": "Árbol a punto de caer en Parque Independencia",
                        "descripcion": "Rama de gran porte amenaza con caer sobre juegos infantiles.",
                        "categoria": "Espacios Verdes",
                        "lugar": { "latitud": -32.9600, "longitud": -60.6550, "localidad": "Rosario", "ciudad": "Rosario", "provincia": "Santa Fe" },
                        "fecha": "25/05/2025",
                        "idUsuario": 4,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Protesta pacífica en el Monumento",
                        "descripcion": "Manifestación interrumpe el tránsito en la zona costera.",
                        "categoria": "Social",
                        "lugar": { "latitud": -32.9477, "longitud": -60.6285, "localidad": "Rosario", "ciudad": "Rosario", "provincia": "Santa Fe" },
                        "fecha": "28/05/2025",
                        "idUsuario": 10,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h25/400/300", "descripcion": "Multitud reunida" } ]
                      },
                      {
                        "titulo": "Corte de luz en Nueva Córdoba",
                        "descripcion": "Apagón afecta a varias manzanas residenciales.",
                        "categoria": "Servicios Públicos",
                        "lugar": { "latitud": -31.4241, "longitud": -64.1895, "localidad": "Córdoba", "ciudad": "Córdoba", "provincia": "Córdoba" },
                        "fecha": "01/06/2025",
                        "idUsuario": 2,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Caño roto en barrio Güemes",
                        "descripcion": "Pérdida de agua potable inunda la calle Belgrano.",
                        "categoria": "Infraestructura",
                        "lugar": { "latitud": -31.4280, "longitud": -64.1920, "localidad": "Córdoba", "ciudad": "Córdoba", "provincia": "Córdoba" },
                        "fecha": "02/06/2025",
                        "idUsuario": 5,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h27/400/300", "descripcion": "Agua brotando del asfalto" }
                        ]
                      },
                      {
                        "titulo": "Feria artesanal obstruye paso peatonal",
                        "descripcion": "Puestos no autorizados en la vereda del Paseo del Buen Pastor.",
                        "categoria": "Espacio Público",
                        "lugar": { "latitud": -31.4255, "longitud": -64.1888, "localidad": "Córdoba", "ciudad": "Córdoba", "provincia": "Córdoba" },
                        "fecha": "03/06/2025",
                        "idUsuario": 9,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Accidente leve en Av. Colón",
                        "descripcion": "Choque entre dos vehículos genera demoras.",
                        "categoria": "Accidente",
                        "lugar": { "latitud": -31.4100, "longitud": -64.2000, "localidad": "Córdoba", "ciudad": "Córdoba", "provincia": "Córdoba" },
                        "fecha": "04/06/2025",
                        "idUsuario": 7,
                        "publicadoAnonimo": true,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h29/400/300", "descripcion": "Autos detenidos" } ]
                      },
                      {
                        "titulo": "Música fuerte en zona residencial",
                        "descripcion": "Ruidos molestos provienen de un local nocturno habilitado.",
                        "categoria": "Convivencia",
                        "lugar": { "latitud": -31.4300, "longitud": -64.1800, "localidad": "Córdoba", "ciudad": "Córdoba", "provincia": "Córdoba" },
                        "fecha": "05/06/2025",
                        "idUsuario": 6,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Playa sucia en La Perla",
                        "descripcion": "Restos de plásticos y botellas tras el fin de semana.",
                        "categoria": "Medio Ambiente",
                        "lugar": { "latitud": -37.9900, "longitud": -57.5500, "localidad": "Mar del Plata", "ciudad": "Mar del Plata", "provincia": "Buenos Aires" },
                        "fecha": "10/06/2025",
                        "idUsuario": 1,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h31a/400/300", "descripcion": "Playa con basura" },
                            { "url": "https://picsum.photos/seed/h31b/400/300", "descripcion": "Detalle de residuos" }
                        ]
                      },
                      {
                        "titulo": "Lobos marinos en la escollera sur",
                        "descripcion": "Avistamiento de gran cantidad de ejemplares, precaución al caminar.",
                        "categoria": "Fauna",
                        "lugar": { "latitud": -38.0300, "longitud": -57.5300, "localidad": "Mar del Plata", "ciudad": "Mar del Plata", "provincia": "Buenos Aires" },
                        "fecha": "11/06/2025",
                        "idUsuario": 4,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h32/400/300", "descripcion": "Lobos marinos descansando" } ]
                      },
                      {
                        "titulo": "Neblina intensa en la costa",
                        "descripcion": "Visibilidad reducida en el paseo costero.",
                        "categoria": "Clima",
                        "lugar": { "latitud": -38.0100, "longitud": -57.5400, "localidad": "Mar del Plata", "ciudad": "Mar del Plata", "provincia": "Buenos Aires" },
                        "fecha": "12/06/2025",
                        "idUsuario": 2,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Veredas rotas en calle Güemes",
                        "descripcion": "Baldosas flojas causan caídas de peatones.",
                        "categoria": "Infraestructura",
                        "lugar": { "latitud": -38.0150, "longitud": -57.5450, "localidad": "Mar del Plata", "ciudad": "Mar del Plata", "provincia": "Buenos Aires" },
                        "fecha": "13/06/2025",
                        "idUsuario": 8,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Festival de cine corta calles céntricas",
                        "descripcion": "Evento cultural genera desvíos de colectivos.",
                        "categoria": "Eventos",
                        "lugar": { "latitud": -38.0000, "longitud": -57.5500, "localidad": "Mar del Plata", "ciudad": "Mar del Plata", "provincia": "Buenos Aires" },
                        "fecha": "14/06/2025",
                        "idUsuario": 5,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h35a/400/300", "descripcion": "Vallas en la calle" },
                            { "url": "https://picsum.photos/seed/h35b/400/300", "descripcion": "Cartel del festival" },
                            { "url": "https://picsum.photos/seed/h35c/400/300", "descripcion": "Gente haciendo fila" }
                        ]
                      },
                      {
                        "titulo": "Manifestación frente a la Casa de Gobierno",
                        "descripcion": "Reclamo gremial ocupa la plaza principal.",
                        "categoria": "Protesta",
                        "lugar": { "latitud": -34.9150, "longitud": -57.9550, "localidad": "La Plata", "ciudad": "La Plata", "provincia": "Buenos Aires" },
                        "fecha": "15/06/2025",
                        "idUsuario": 3,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Árboles sin podar tapan luminarias",
                        "descripcion": "Zona oscura e insegura por falta de mantenimiento.",
                        "categoria": "Seguridad",
                        "lugar": { "latitud": -34.9200, "longitud": -57.9600, "localidad": "La Plata", "ciudad": "La Plata", "provincia": "Buenos Aires" },
                        "fecha": "16/06/2025",
                        "idUsuario": 7,
                        "publicadoAnonimo": true,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h37/400/300", "descripcion": "Luz tapada por ramas" } ]
                      },
                      {
                        "titulo": "Feria de alimentos en Plaza Moreno",
                        "descripcion": "Venta de productos orgánicos a precios accesibles.",
                        "categoria": "Comercio",
                        "lugar": { "latitud": -34.9210, "longitud": -57.9540, "localidad": "La Plata", "ciudad": "La Plata", "provincia": "Buenos Aires" },
                        "fecha": "17/06/2025",
                        "idUsuario": 9,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Choque en diagonal 74",
                        "descripcion": "Moto y auto colisionan, ambulancia en camino.",
                        "categoria": "Accidente",
                        "lugar": { "latitud": -34.9100, "longitud": -57.9500, "localidad": "La Plata", "ciudad": "La Plata", "provincia": "Buenos Aires" },
                        "fecha": "18/06/2025",
                        "idUsuario": 10,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h39/400/300", "descripcion": "Vehículos dañados" }
                        ]
                      },
                      {
                        "titulo": "Mural vandalizado en el centro cultural",
                        "descripcion": "Pintadas arruinan obra de arte urbano reciente.",
                        "categoria": "Vandalismo",
                        "lugar": { "latitud": -34.9250, "longitud": -57.9450, "localidad": "La Plata", "ciudad": "La Plata", "provincia": "Buenos Aires" },
                        "fecha": "19/06/2025",
                        "idUsuario": 6,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Demoras en el Puente Colgante",
                        "descripcion": "Trabajos de mantenimiento reducen la calzada.",
                        "categoria": "Tránsito",
                        "lugar": { "latitud": -31.6350, "longitud": -60.6800, "localidad": "Santa Fe", "ciudad": "Santa Fe", "provincia": "Santa Fe" },
                        "fecha": "20/06/2025",
                        "idUsuario": 2,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h41/400/300", "descripcion": "Obras en el puente" } ]
                      },
                      {
                        "titulo": "Plaga de mosquitos en la costanera",
                        "descripcion": "Imposible permanecer al aire libre sin repelente.",
                        "categoria": "Salud",
                        "lugar": { "latitud": -31.6250, "longitud": -60.6850, "localidad": "Santa Fe", "ciudad": "Santa Fe", "provincia": "Santa Fe" },
                        "fecha": "21/06/2025",
                        "idUsuario": 5,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Fiesta patronal en la catedral",
                        "descripcion": "Celebración religiosa con gran concurrencia.",
                        "categoria": "Cultura",
                        "lugar": { "latitud": -31.6400, "longitud": -60.7000, "localidad": "Santa Fe", "ciudad": "Santa Fe", "provincia": "Santa Fe" },
                        "fecha": "22/06/2025",
                        "idUsuario": 1,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h43a/400/300", "descripcion": "Procesión" },
                            { "url": "https://picsum.photos/seed/h43b/400/300", "descripcion": "Fuegos artificiales" }
                        ]
                      },
                      {
                        "titulo": "Pérdida de gas en escuela céntrica",
                        "descripcion": "Evacuación preventiva de alumnos y docentes.",
                        "categoria": "Emergencia",
                        "lugar": { "latitud": -31.6300, "longitud": -60.6900, "localidad": "Santa Fe", "ciudad": "Santa Fe", "provincia": "Santa Fe" },
                        "fecha": "23/06/2025",
                        "idUsuario": 4,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h44/400/300", "descripcion": "Camión de gasistas" }
                        ]
                      },
                      {
                        "titulo": "Nuevo parque inaugurado en zona norte",
                        "descripcion": "Espacio verde recuperado para los vecinos.",
                        "categoria": "Obras Públicas",
                        "lugar": { "latitud": -31.6100, "longitud": -60.7100, "localidad": "Santa Fe", "ciudad": "Santa Fe", "provincia": "Santa Fe" },
                        "fecha": "24/06/2025",
                        "idUsuario": 8,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h45a/400/300", "descripcion": "Juegos nuevos" },
                            { "url": "https://picsum.photos/seed/h45b/400/300", "descripcion": "Cinta de inauguración" },
                            { "url": "https://picsum.photos/seed/h45c/400/300", "descripcion": "Bancos pintados" },
                            { "url": "https://picsum.photos/seed/h45d/400/300", "descripcion": "Vista aérea" },
                            { "url": "https://picsum.photos/seed/h45e/400/300", "descripcion": "Niños jugando" }
                        ]
                      },
                      {
                        "titulo": "Nieve acumulada en Cerro Castor",
                        "descripcion": "Condiciones ideales para esquí, precaución en rutas.",
                        "categoria": "Clima",
                        "lugar": { "latitud": -54.7500, "longitud": -68.0000, "localidad": "Ushuaia", "ciudad": "Ushuaia", "provincia": "Tierra del Fuego" },
                        "fecha": "01/07/2025",
                        "idUsuario": 3,
                        "publicadoAnonimo": false,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h46/400/300", "descripcion": "Montaña nevada" } ]
                      },
                      {
                        "titulo": "Viento fuerte suspende vuelos",
                        "descripcion": "Aeropuerto cerrado temporalmente por ráfagas.",
                        "categoria": "Transporte",
                        "lugar": { "latitud": -54.8000, "longitud": -68.3000, "localidad": "Ushuaia", "ciudad": "Ushuaia", "provincia": "Tierra del Fuego" },
                        "fecha": "02/07/2025",
                        "idUsuario": 7,
                        "publicadoAnonimo": true,
                        "multimedia": []
                      },
                      {
                        "titulo": "Avistamiento de orcas en el canal",
                        "descripcion": "Turistas reportan presencia de cetáceos cerca de la costa.",
                        "categoria": "Fauna",
                        "lugar": { "latitud": -54.8100, "longitud": -68.3100, "localidad": "Ushuaia", "ciudad": "Ushuaia", "provincia": "Tierra del Fuego" },
                        "fecha": "03/07/2025",
                        "idUsuario": 9,
                        "publicadoAnonimo": false,
                        "multimedia": [ 
                            { "url": "https://picsum.photos/seed/h48a/400/300", "descripcion": "Aleta de orca" },
                            { "url": "https://picsum.photos/seed/h48b/400/300", "descripcion": "Barco turístico cerca" }
                        ]
                      },
                      {
                        "titulo": "Caminata solidaria por el centro",
                        "descripcion": "Evento benéfico recauda fondos para hospital local.",
                        "categoria": "Solidaridad",
                        "lugar": { "latitud": -54.8050, "longitud": -68.3050, "localidad": "Ushuaia", "ciudad": "Ushuaia", "provincia": "Tierra del Fuego" },
                        "fecha": "04/07/2025",
                        "idUsuario": 6,
                        "publicadoAnonimo": false,
                        "multimedia": []
                      },
                      {
                        "titulo": "Aumento de precios en supermercados",
                        "descripcion": "Quejas vecinales por el costo de la canasta básica.",
                        "categoria": "Economía",
                        "lugar": { "latitud": -54.8080, "longitud": -68.3080, "localidad": "Ushuaia", "ciudad": "Ushuaia", "provincia": "Tierra del Fuego" },
                        "fecha": "05/07/2025",
                        "idUsuario": 2,
                        "publicadoAnonimo": true,
                        "multimedia": [ { "url": "https://picsum.photos/seed/h50/400/300", "descripcion": "Góndola de supermercado" } ]
                      }
                    ]
                """;

                // B. Convertir JSON String a Lista de Objetos Java
                ObjectMapper mapper = new ObjectMapper();
                List<DinamicaHechoInputDTO> listaHechos = mapper.readValue(
                        jsonHechos,
                        new TypeReference<List<DinamicaHechoInputDTO>>(){}
                );

                List<DinamicaHechoInputDTO> tanda1 = listaHechos.subList(0, 10);
                List<DinamicaHechoInputDTO> tanda2 = listaHechos.subList(10, 20);
                List<DinamicaHechoInputDTO> tanda3 = listaHechos.subList(20, 30);
                List<DinamicaHechoInputDTO> tanda4 = listaHechos.subList(30, 40);
                List<DinamicaHechoInputDTO> tanda5 = listaHechos.subList(40, 50);

                // C. Enviar con WebClient
                var urlHechos = "http://localhost:8080/din/priv/hechos/import";
                WebClient webClient = WebClient.create(urlHechos);

                webClient.post()
                        .header("X-ADMIN-TOKEN", "GRUPO-28")
                        .bodyValue(tanda1)
                        .retrieve()
                        .toBodilessEntity()
                        .block();

                webClient.post()
                        .header("X-ADMIN-TOKEN", "GRUPO-28")
                        .bodyValue(tanda2)
                        .retrieve()
                        .toBodilessEntity()
                        .block(); // <--- Espera a que termine la Tanda 2

                webClient.post()
                        .header("X-ADMIN-TOKEN", "GRUPO-28")
                        .bodyValue(tanda3)
                        .retrieve()
                        .toBodilessEntity()
                        .block(); // <--- Espera a que termine la Tanda 2

                webClient.post()
                        .header("X-ADMIN-TOKEN", "GRUPO-28")
                        .bodyValue(tanda4)
                        .retrieve()
                        .toBodilessEntity()
                        .block(); // <--- Espera a que termine la Tanda 2

                webClient.post()
                        .header("X-ADMIN-TOKEN", "GRUPO-28")
                        .bodyValue(tanda5)
                        .retrieve()
                        .toBodilessEntity()
                        .block(); // <--- Espera a que termine la Tanda 2

            } catch (Exception e) {
                e.printStackTrace(); // O usar Logger
            }
        }
    }

    @GetMapping("/health")
    public String health() {
        return "Usuario Controller is up and running!";
    }

    @PostMapping("/signIn")
    public ResponseEntity<?> signIn(
            @Valid @RequestBody SignUsuarioInputDTO signUsuarioInputDTO
    ) {
        try {
            UsuarioOutputDTO u = this.usuarioService.signIn(signUsuarioInputDTO);
            return ResponseEntity.status(201).body(u);
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(400).body(b.getMessage());
        }
    }

    @PostMapping("/logIn")
    public ResponseEntity<?> logIn(@Valid @RequestBody LogUsuarioInputDTO logUsuarioInputDTO
    ) {
        try {
            UsuarioOutputDTO u = this.usuarioService.logIn(logUsuarioInputDTO);
            return ResponseEntity.status(202).body(u);
        } catch (UnauthorizedException u) {
            return ResponseEntity.status(401).body(u.getMessage());
        }
    }

    @PostMapping("/auth/refresh")
    public ResponseEntity<?> refreshToken(
            @Valid @RequestBody RefreshTokenDTO refreshTokenDTO
    ) {
        try {
            var u = this.usuarioService.refreshToken(refreshTokenDTO.getRefreshToken());
            return ResponseEntity.status(200).body(u);
        } catch (UnauthorizedException u) {
            return ResponseEntity.status(401).body(u.getMessage());
        }
    }

    // Para tests
    @PostMapping("/crearVarios")
    public ResponseEntity<?> crearVariosUsuarios(
            @Valid @RequestBody List<SignUsuarioInputDTO> usuariosMono
    ) {
        try {
            String s = this.usuarioService.crearVariosUsuarios(usuariosMono);
            return ResponseEntity.status(200).body(s);
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(400).body(b.getMessage());
        }
    }
}
