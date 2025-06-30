package controllers.privada.proxy;

import jakarta.validation.Valid;
import models.dtos.input.proxy.SwaggerUserInputDTO;
import models.dtos.output.proxy.response.SwaggerResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.proxy.ISwaggerLoginService;

@Profile("Proxy")
@RestController
@RequestMapping("/api/priv/login")
public class SwaggerLoginController {
    private ISwaggerLoginService swaggerLoginService;

    public SwaggerLoginController(ISwaggerLoginService swaggerLoginService) {
        this.swaggerLoginService = swaggerLoginService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping
    public Mono<SwaggerResponse> login(
            @Valid @RequestBody SwaggerUserInputDTO user
    ) {
        return this.swaggerLoginService.login(user);
    }
}
