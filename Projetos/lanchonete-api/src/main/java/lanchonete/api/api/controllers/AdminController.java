package lanchonete.api.api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/acesso")
    public Map<String, String> verificarAcesso() {

        return Map.of(
                "mensagem",
                "Acesso administrativo autorizado"
        );
    }
}