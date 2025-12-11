package estatica.models.entities.ImportadorHechos;

import agregacion.models.dto.NominatimResponseDTO;
import agregacion.models.entities.LugarA;
import com.opencsv.CSVReader;
import estatica.models.dto.output.ApiResponseWrapper;
import estatica.models.dto.output.RespuestaApiDTO;
import estatica.models.entities.*;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import utils.ParseFecha;

import java.io.*;
import java.util.ArrayList;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ImportadorHechosCSV implements AdapterImportadorDeHechos {

    private WebClient nominatimWebClient = WebClient.builder()
            .baseUrl("https://nominatim.openstreetmap.org")
            .defaultHeader(HttpHeaders.USER_AGENT, "MiAppDeEstaica/1.0")
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();

    @Override
    public List<HechoEstatica> importarHechos(MultipartFile file) {
        Map<String, HechoEstatica> hechosCsv = new HashMap<>();

        try (Reader reader = new InputStreamReader(file.getInputStream())) {
            CSVReader csvReader = new CSVReader(reader);
            String[] datos;
            csvReader.readNext();

            while ((datos = csvReader.readNext()) != null) {
                if(datos.length != 6) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Datos mal enviados, no se importan los hechos"
                    );
                }

                String titulo = datos[0];
                if(hechosCsv.containsKey(titulo)) {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Ya existe un hecho con el nombre " + titulo + ", no se importan los hechos"
                    );
                }

                String descripcion = datos[1];

                String nombreCategoria = datos[2];
                CategoriaE categoria = new CategoriaE();
                categoria.setNombre(nombreCategoria);

                Double latitud = Double.parseDouble(datos[3]);
                Double longitud = Double.parseDouble(datos[4]);

                LugarE lugar = this.obtenerUbicacion(latitud, longitud);
                lugar.limpiarLugar();

                Date fechaAcontecimiento = ParseFecha.parseFecha(datos[5]);

                HechoEstatica hecho = new HechoEstatica(
                        titulo,
                        descripcion,
                        categoria,
                        lugar,
                        fechaAcontecimiento
                );

                hechosCsv.put(hecho.getTitulo(), hecho);
            }
        }

         catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al importar el CSV: " + e.getMessage(), e);
        }

        return new ArrayList<>(hechosCsv.values());
    }

    private LugarE obtenerUbicacion(Double latitud, Double longitud) {
        try {
            NominatimResponseDTO response = this.nominatimWebClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/reverse")
                            .queryParam("format", "jsonv2")
                            .queryParam("lat", latitud)
                            .queryParam("lon", longitud)
                            .queryParam("accept-language", "es-ES")
                            .build()
                    )
                    .header(HttpHeaders.USER_AGENT, "MiAppDeAgregacion/1.0")
                    .retrieve()
                    .bodyToMono(NominatimResponseDTO.class)
                    .block();

            LugarE nuevoLugar = new LugarE();
            nuevoLugar.setLatitud(latitud);
            nuevoLugar.setLongitud(longitud);

            if (response != null) {
                nuevoLugar.setProvincia(response.getAddress().getState());
                nuevoLugar.setCiudad(response.getAddress().getCity());
                nuevoLugar.setLocalidad(response.getAddress().getSuburb());
            }

            return nuevoLugar;
        } catch (Exception e) {
            LugarE lugarFallido = new LugarE();
            lugarFallido.setCiudad("Desconocida");
            return lugarFallido;
        }
    }
}