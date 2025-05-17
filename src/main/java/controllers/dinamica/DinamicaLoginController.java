package controllers.dinamica;

import models.repositories.IUsuarioRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/din/login")
public class DinamicaLoginController {
    private IUsuarioRepository usuarioRepository;

    public DinamicaLoginController(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // TODO: Hacer el service del usuario de dinamica
}
