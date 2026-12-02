package lanchonete.api.application.services;

import lanchonete.api.api.dtos.AuthResponse;
import lanchonete.api.api.dtos.CadastroUsuarioRequest;
import lanchonete.api.api.dtos.LoginRequest;
import lanchonete.api.api.dtos.UsuarioResponse;

import lanchonete.api.domain.entities.Usuario;
import lanchonete.api.domain.enums.PerfilUsuario;

import lanchonete.api.infrastructure.repositories.UsuarioRepository;
import lanchonete.api.infrastructure.security.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UsuarioRepository repository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // Cadastro de usuário
    public UsuarioResponse cadastrar(CadastroUsuarioRequest request) {

        if (repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este e-mail já está cadastrado"
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNome(request.nome());
        usuario.setEmail(request.email());

        // Armazena a senha criptografada com BCrypt
        usuario.setSenha(
                passwordEncoder.encode(request.senha())
        );

        // Cadastro público sempre cria CLIENTE
        usuario.setPerfil(PerfilUsuario.CLIENTE);

        Usuario salvo = repository.save(usuario);

        return UsuarioResponse.fromEntity(salvo);
    }

    // Login
    public AuthResponse login(LoginRequest request) {

        Usuario usuario = repository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "E-mail ou senha inválidos"
                ));

        boolean senhaValida = passwordEncoder.matches(
                request.senha(),
                usuario.getSenha()
        );

        if (!senhaValida) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "E-mail ou senha inválidos"
            );
        }

        String token = jwtService.gerarToken(usuario);

        return new AuthResponse(
                token,
                "Bearer",
                86400,
                UsuarioResponse.fromEntity(usuario)
        );
    }

    // Consultar usuário autenticado
    public UsuarioResponse buscarPorEmail(String email) {

        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado"
                ));

        return UsuarioResponse.fromEntity(usuario);
    }
}