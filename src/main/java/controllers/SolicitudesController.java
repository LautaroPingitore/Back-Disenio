package controllers;


import models.dtos.input.ColeccionInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.entities.Coleccion;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.web.bind.annotation.*;
import services.IHechoService;
import services.impl.ColeccionService;


@RestController
@RequestMapping("/solicitudes")
public class SolicitudesController {

}
