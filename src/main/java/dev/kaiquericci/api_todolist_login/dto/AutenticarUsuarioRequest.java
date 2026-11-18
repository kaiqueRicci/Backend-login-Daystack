package dev.kaiquericci.api_todolist_login.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AutenticarUsuarioRequest(
        @NotBlank
        @Email
        String email,

        @NotBlank
        String senha
) {
}
