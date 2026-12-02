package lanchonete.api.api.controllers;

import jakarta.validation.Valid;

import lanchonete.api.api.dtos.AuthResponse;
import lanchonete.api.api.dtos.CadastroUsuarioRequest;
import lanchonete.api.api.dtos.LoginRequest;
import lanchonete.api.api.dtos.UsuarioResponse;

import lanchonete.api.application.services.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Cadastro
    @PostMapping("/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrar(
            @Valid @RequestBody CadastroUsuarioRequest request) {

        return authService.cadastrar(request);
    }

    // Login
    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }

    // Consultar usuario autenticado
    @GetMapping("/me")
    public UsuarioResponse meuPerfil(
            @AuthenticationPrincipal UserDetails usuario) {

        return authService.buscarPorEmail(
                usuario.getUsername()
        );
    }
}