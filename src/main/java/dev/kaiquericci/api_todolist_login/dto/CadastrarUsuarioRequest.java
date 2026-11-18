package dev.kaiquericci.api_todolist_login.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CadastrarUsuarioRequest(

        @NotBlank
        String nome,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^\\p{L}\\p{N}\\s])\\S{8,}$",
                message = "A senha deve ter pelo menos 8 caracteres, com letra maiúscula, "
                        + "letra minúscula, número e caractere especial, sem espaços."
        )
        String senha

) {
}