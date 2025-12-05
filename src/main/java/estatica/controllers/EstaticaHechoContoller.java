package estatica.controllers;

import estatica.models.dto.output.EPageOutputDTO;
import estatica.models.entities.Notificador;
import estatica.services.IEstaticaHechoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/esta/priv/hechos")
public class EstaticaHechoContoller {
    private IEstaticaHechoService hechoService;

    public EstaticaHechoContoller(IEstaticaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @RequestMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EPageOutputDTO> importHechos(
            @RequestPart("file") MultipartFile file,
            @RequestHeader("URL") String url,
            @RequestHeader("TOKEN") String token,
            @RequestHeader("HEADER") String header
    ) {

        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            EPageOutputDTO response = this.hechoService.importHechos(new Notificador(url, token, header), file);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}
