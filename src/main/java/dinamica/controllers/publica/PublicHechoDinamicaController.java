package dinamica.controllers.publica;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import jakarta.validation.Valid;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import dinamica.services.IDinamicaHechoService;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/din/hechos")
public class PublicHechoDinamicaController {
    private IDinamicaHechoService hechoService;

    public PublicHechoDinamicaController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @PostMapping(path = "/new")
    public ResponseEntity<?> createHecho(
            @Valid @RequestPart("datos") DinamicaHechoInputDTO hechoInputDTO,
            @RequestPart(value = "fichero", required = false) MultipartFile fichero
    ) {
        try {
            DinamicaHechoOutputDTO d = this.hechoService.create(hechoInputDTO, fichero);
            return ResponseEntity.status(201).body(d);
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(400).body(b.getMessage());
        }
    }

    @PostMapping("/{idHecho}")
    public ResponseEntity<?> updateHecho(
            @PathVariable Long idHecho,
            @RequestParam Long idUsuario,
            @RequestBody SolicitudCambioInputDTO solicitudCambioInputDTO
    ) {
        try {
            System.out.println(solicitudCambioInputDTO);
            SolicitudCambioOutputDTO s = this.hechoService.update(idHecho, solicitudCambioInputDTO, idUsuario);
            return ResponseEntity.status(201).body(s);
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        } catch (BadRequestException n) {
            return ResponseEntity.status(400).body(n.getMessage());
        }
    }
}


