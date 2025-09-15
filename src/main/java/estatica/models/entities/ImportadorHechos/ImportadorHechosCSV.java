package estatica.models.entities.ImportadorHechos;

import com.opencsv.CSVReader;
import estatica.models.dto.output.ApiResponseWrapper;
import estatica.models.dto.output.RespuestaApiDTO;
import estatica.models.entities.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import utils.ParseFecha;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class ImportadorHechosCSV implements AdapterImportadorDeHechos {

    private String apiUrl = "https://apis.datos.gob.ar/georef/api/v2.0";
    private WebClient webClient = WebClient.builder().baseUrl(apiUrl).build();

    @Override
    public List<HechoEstatica> importarHechos(String path) {
        Map<String, HechoEstatica> hechosCsv = Map.of();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] datos;
            reader.readNext();

            while ((datos = reader.readNext()) != null) {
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

                Long latitud = Long.parseLong(datos[3]);
                Long longitud = Long.parseLong(datos[4]);

                RespuestaApiDTO rta = this.obtenerUbicacion(latitud, longitud);

                ProvinciaE provincia = new ProvinciaE(rta.getProvinciaId(), rta.getProvincia());
                CiudadE ciudad = new CiudadE(rta.getCiudadId(), rta.getCiudad(), provincia);
                LocalidadE localidad = new LocalidadE(rta.getLocalidadId(), rta.getLocalidad(), ciudad);

                LugarE lugar = new LugarE();
                lugar.setLatitud(latitud);
                lugar.setLongitud(longitud);
                lugar.setLocalidad(localidad);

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

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return new ArrayList<>(hechosCsv.values());
    }

    private RespuestaApiDTO obtenerUbicacion(Long lat, Long lon) {
        ApiResponseWrapper response = webClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/ubicacion")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("aplanar", true)
                        .queryParam("campos", "estandar")
                        .build()
                )
                .retrieve()
                .bodyToMono(ApiResponseWrapper.class)
                .block();

        return response != null ? response.getUbicacion() : null;
    }
}