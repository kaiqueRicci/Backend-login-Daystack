package dev.kaiquericci.api_todolist_login.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CadastrarUsuarioResponse(
        UUID idUsuario,
        String nome,
        String email,
        LocalDateTime dataHoraAcesso,
        String perfil
) {
}
