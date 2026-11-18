package dev.kaiquericci.api_todolist_login.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record DadosUsuarioResponse(
        UUID id,
        String nome,
        String email,
        String perfil,
        LocalDateTime dataHoraCriacao
) {
}
