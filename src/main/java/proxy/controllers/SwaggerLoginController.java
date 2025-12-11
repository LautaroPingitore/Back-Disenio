package proxy.controllers;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import proxy.models.dto.input.SwaggerUserInputDTO;
import proxy.models.dto.output.response.SwaggerResponse;
import proxy.services.ISwaggerLoginService;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/priv/login")
public class SwaggerLoginController {
    private ISwaggerLoginService swaggerLoginService;

    public SwaggerLoginController(ISwaggerLoginService swaggerLoginService) {
        this.swaggerLoginService = swaggerLoginService;
    }

    @PostMapping
    public Mono<SwaggerResponse> login(
            @RequestBody @Valid SwaggerUserInputDTO dto
    ) {
        return this.swaggerLoginService.login(dto);
    }
}
