package rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Tag(name = "Ping", description = "Служебный эндпоинт для проверки работоспособности")
public class PingController {

    @Operation(summary = "Проверка работоспособности сервиса")
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}

