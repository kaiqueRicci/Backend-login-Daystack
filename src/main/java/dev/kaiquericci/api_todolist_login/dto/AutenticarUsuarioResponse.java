package dev.kaiquericci.api_todolist_login.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record AutenticarUsuarioResponse(
        String mensagem,
        UUID usuarioId,
        String nome,
        String email,
        String perfil,
        LocalDateTime dataHoraAcesso,
        String accessToken
) {
}
