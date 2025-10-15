package agregacion.controllers.privada;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import agregacion.models.dto.input.ColeccionInputDTO;
import agregacion.models.dto.input.UpdateColeccionInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import agregacion.services.IColeccionService;


@RestController
@RequestMapping("/agre/priv/colecciones")
public class ColeccionController {

    private IColeccionService coleccionService;

    public ColeccionController(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @Transactional
    @PostMapping("/new")
    public ResponseEntity<?> craeteColeccion(
            @Valid @RequestBody ColeccionInputDTO coleccionInputDTO
    ) {
        try {
            var c = this.coleccionService.create(coleccionInputDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(c);
        } catch (ConflictException c) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(c.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(b.getMessage());
        }
    }

    @PutMapping("/{idColeccion}")
    public ResponseEntity<ColeccionOutputDTO> updateColeccion(
            @PathVariable Long idColeccion,
            @Valid @RequestBody UpdateColeccionInputDTO coleccionInputDTO
    ) {
        try {
            var c = this.coleccionService.update(idColeccion, coleccionInputDTO);
            return ResponseEntity.status(HttpStatus.OK).body(c);
        } catch (NotFoundException n) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (ConflictException c) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (BadRequestException b) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{idColeccion}")
    public ResponseEntity<String> deleteColeccion(
            @PathVariable Long idColeccion
    ) {
        try {
            this.coleccionService.deleteById(idColeccion);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Coleccion borrada correctamente");
        } catch (NotFoundException n) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(n.getMessage());
        }
    }

    // Para tests
    @GetMapping("/hechosTotales")
    public Mono<PageOutputDTO> getHechosTotales(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);

        return this.coleccionService.getHechosTotales(paginacion);
    }

}
