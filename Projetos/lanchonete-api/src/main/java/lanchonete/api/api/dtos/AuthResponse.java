package lanchonete.api.api.dtos;

public record AuthResponse(

        String token,
        String tipo,
        long expiraEmSegundos,
        UsuarioResponse usuario

) {
}