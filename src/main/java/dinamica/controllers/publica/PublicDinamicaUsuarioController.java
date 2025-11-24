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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaUsuarioService;

import java.util.List;


@RestController
@RequestMapping("/din")
public class PublicDinamicaUsuarioController {
    private IDinamicaUsuarioService usuarioService;

    public PublicDinamicaUsuarioController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void inicializarDatos() {
        // Chequeo de inicialización
        if(!usuarioService.existeUsuario("lautaro")) {

            // 1. Crear Usuarios
            List<SignUsuarioInputDTO> usuarios = List.of(
                    new SignUsuarioInputDTO("lautaro", "lautaro@example.com", "Prueba123!", "15/03/2001"),
                    new SignUsuarioInputDTO("santino", "santino@example.com", "Prueba123!", "22/07/2002"),
                    new SignUsuarioInputDTO("fran", "fran@example.com", "Prueba123!", "10/11/2000"),
                    new SignUsuarioInputDTO("luka", "luka@example.com", "Prueba123!", "05/01/2003"),
                    new SignUsuarioInputDTO("juancruz", "juancruz@example.com", "Prueba123!", "30/09/1999")
            );
            this.crearVariosUsuarios(usuarios);
            usuarioService.hacerAdmin(1L);

            // 2. Importar Hechos desde el JSON
            try {
                // A. Definimos el JSON en un Text Block (Java 15+)
                String jsonHechos = """
                [
                  {
                    "titulo": "Hecho Adicional 1",
                    "descripcion": "Descripción del evento número 1.",
                    "categoria": "Problema",
                    "lugar": { "latitud": 201, "longitud": 501, "localidad": "Palermo", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "16/06/2020",
                    "idUsuario": 2,
                    "publicadoAnonimo": true,
                    "multimedia": [ { "url": "https://picsum.photos/seed/hecho1/400/300", "descripcion": "Foto del problema reportado" } ]
                  },
                  {
                    "titulo": "Reporte ciudadano 2",
                    "descripcion": "Descripción del evento número 2.",
                    "categoria": "Mejora",
                    "lugar": { "latitud": 202, "longitud": 502, "localidad": "Recoleta", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "17/06/2020",
                    "idUsuario": 3,
                    "publicadoAnonimo": false,
                    "multimedia": []
                  },
                  {
                    "titulo": "Hecho Adicional 3",
                    "descripcion": "Descripción del evento número 3.",
                    "categoria": "Nuevo",
                    "lugar": { "latitud": 203, "longitud": 503, "localidad": "Belgrano", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "18/06/2020",
                    "idUsuario": 4,
                    "publicadoAnonimo": true,
                    "multimedia": [
                      { "url": "https://picsum.photos/seed/hecho3a/400/300", "descripcion": "Foto 1 del evento 3" },
                      { "url": "https://picsum.photos/seed/hecho3b/400/300", "descripcion": "Foto 2 del evento 3" }
                    ]
                  },
                  {
                    "titulo": "Avistamiento 4",
                    "descripcion": "Descripción del evento número 4.",
                    "categoria": "Reporte",
                    "lugar": { "latitud": 204, "longitud": 504, "localidad": "Saavedra", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "19/06/2020",
                    "idUsuario": 5,
                    "publicadoAnonimo": false,
                    "multimedia": [ { "url": "https://picsum.photos/seed/hecho4/400/300", "descripcion": "Evidencia del avistamiento" } ]
                  },
                  {
                    "titulo": "Hecho Adicional 5",
                    "descripcion": "Descripción del evento número 5.",
                    "categoria": "Problema",
                    "lugar": { "latitud": 205, "longitud": 505, "localidad": "Caballito", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "20/06/2020",
                    "idUsuario": 2,
                    "publicadoAnonimo": true,
                    "multimedia": []
                  },
                  {
                    "titulo": "Mejora Propuesta 6",
                    "descripcion": "Descripción del evento número 6.",
                    "categoria": "Mejora",
                    "lugar": { "latitud": 206, "longitud": 506, "localidad": "Flores", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "21/06/2020",
                    "idUsuario": 3,
                    "publicadoAnonimo": false,
                    "multimedia": [ { "url": "https://picsum.photos/seed/hecho6/400/300", "descripcion": "Foto de la propuesta" } ]
                  },
                  {
                    "titulo": "Hecho Adicional 7",
                    "descripcion": "Descripción del evento número 7.",
                    "categoria": "Nuevo",
                    "lugar": { "latitud": 207, "longitud": 507, "localidad": "Almagro", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "22/06/2020",
                    "idUsuario": 4,
                    "publicadoAnonimo": true,
                    "multimedia": [
                      { "url": "https://picsum.photos/seed/hecho7a/400/300", "descripcion": "Foto 1" },
                      { "url": "https://picsum.photos/seed/hecho7b/400/300", "descripcion": "Foto 2" }
                    ]
                  },
                  {
                    "titulo": "Reporte ciudadano 8",
                    "descripcion": "Descripción del evento número 8.",
                    "categoria": "Reporte",
                    "lugar": { "latitud": 208, "longitud": 508, "localidad": "Villa Crespo", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "23/06/2020",
                    "idUsuario": 5,
                    "publicadoAnonimo": false,
                    "multimedia": []
                  },
                  {
                    "titulo": "Hecho Adicional 9",
                    "descripcion": "Descripción del evento número 9.",
                    "categoria": "Problema",
                    "lugar": { "latitud": 209, "longitud": 509, "localidad": "San Telmo", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "24/06/2020",
                    "idUsuario": 2,
                    "publicadoAnonimo": true,
                    "multimedia": [ { "url": "https://picsum.photos/seed/hecho9/400/300", "descripcion": "Detalle del problema" } ]
                  },
                  {
                    "titulo": "Avistamiento 10",
                    "descripcion": "Descripción del evento número 10.",
                    "categoria": "Nuevo",
                    "lugar": { "latitud": 210, "longitud": 510, "localidad": "La Boca", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "25/06/2020",
                    "idUsuario": 3,
                    "publicadoAnonimo": false,
                    "multimedia": [
                      { "url": "https://picsum.photos/seed/hecho10a/400/300", "descripcion": "Foto 1 del evento 10" },
                      { "url": "https://picsum.photos/seed/hecho10b/400/300", "descripcion": "Foto 2 del evento 10" }
                    ]
                  },
                  {
                    "titulo": "Hecho Adicional 11",
                    "descripcion": "Descripción del evento número 11.",
                    "categoria": "Mejora",
                    "lugar": { "latitud": 211, "longitud": 511, "localidad": "Barracas", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "26/06/2020",
                    "idUsuario": 4,
                    "publicadoAnonimo": true,
                    "multimedia": []
                  },
                  {
                    "titulo": "Reporte ciudadano 12",
                    "descripcion": "Descripción del evento número 12.",
                    "categoria": "Reporte",
                    "lugar": { "latitud": 212, "longitud": 512, "localidad": "Colegiales", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "27/06/2020",
                    "idUsuario": 5,
                    "publicadoAnonimo": false,
                    "multimedia": [ { "url": "https://picsum.photos/seed/hecho12/400/300", "descripcion": "Foto del reporte" } ]
                  },
                  {
                    "titulo": "Hecho Adicional 13",
                    "descripcion": "Descripción del evento número 13.",
                    "categoria": "Problema",
                    "lugar": { "latitud": 213, "longitud": 513, "localidad": "Nuñez", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "28/06/2020",
                    "idUsuario": 2,
                    "publicadoAnonimo": true,
                    "multimedia": []
                  },
                  {
                    "titulo": "Avistamiento 14",
                    "descripcion": "Descripción del evento número 14.",
                    "categoria": "Nuevo",
                    "lugar": { "latitud": 214, "longitud": 514, "localidad": "Villa Urquiza",
                    "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "29/06/2020",
                    "idUsuario": 3,
                    "publicadoAnonimo": false,
                    "multimedia": [
                      { "url": "https://picsum.photos/seed/hecho14a/400/300", "descripcion": "Foto 1 del avistamiento" },
                      { "url": "https://picsum.photos/seed/hecho14b/400/300", "descripcion": "Foto 2 del avistamiento" }
                    ]
                  },
                  {
                    "titulo": "Hecho Adicional 15",
                    "descripcion": "Descripción del evento número 15.",
                    "categoria": "Mejora",
                    "lugar": { "latitud": 215, "longitud": 515, "localidad": "Paternal", "ciudad": "Caba", "provincia": "BsAs" },
                    "fecha": "30/06/2020",
                    "idUsuario": 4,
                    "publicadoAnonimo": true,
                    "multimedia": [ { "url": "https://picsum.photos/seed/hecho15/400/300", "descripcion": "Foto de la mejora final" } ]
                  }
                ]
                """;

                // B. Convertir JSON String a Lista de Objetos Java
                ObjectMapper mapper = new ObjectMapper();
                List<DinamicaHechoInputDTO> listaHechos = mapper.readValue(jsonHechos, new TypeReference<List<DinamicaHechoInputDTO>>(){});

                // C. Enviar con WebClient
                var urlHechos = "http://localhost:8080/din/priv/hechos/import";
                WebClient webClient = WebClient.create(urlHechos);

                webClient.post()
                        .header("X-ADMIN-TOKEN", "GRUPO-28")
                        .bodyValue(listaHechos) // Usamos bodyValue porque ya tenemos la lista
                        .retrieve()
                        .toBodilessEntity()
                        .subscribe(); // O .block() si necesitas esperar a que termine sí o sí antes de levantar la app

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
