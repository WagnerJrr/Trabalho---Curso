package lanchonete.api.api.dtos;

import lanchonete.api.domain.entities.Usuario;
import lanchonete.api.domain.enums.PerfilUsuario;

import java.time.LocalDateTime;

public record UsuarioResponse(

        Long id,
        String nome,
        String email,
        PerfilUsuario perfil,
        LocalDateTime criadoEm

) {

    public static UsuarioResponse fromEntity(Usuario usuario) {

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil(),
                usuario.getCriadoEm()
        );

    }
}