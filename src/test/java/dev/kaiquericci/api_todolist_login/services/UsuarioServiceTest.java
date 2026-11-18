package dev.kaiquericci.api_todolist_login.services;

import dev.kaiquericci.api_todolist_login.config.TokenProvider;
import dev.kaiquericci.api_todolist_login.dto.*;
import dev.kaiquericci.api_todolist_login.entities.*;
import dev.kaiquericci.api_todolist_login.exceptions.EmailJaCadastradoException;
import dev.kaiquericci.api_todolist_login.repositories.*;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServiceTest {
    private final UsuarioRepository usuarios = mock(UsuarioRepository.class);
    private final PerfilRepository perfis = mock(PerfilRepository.class);
    private final TokenProvider tokens = mock(TokenProvider.class);
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final UsuarioService service = new UsuarioService(usuarios, perfis, encoder, tokens);

    @Test
    void cadastroSalvaHashDaSenha() {
        var perfil = new Perfil();
        perfil.setNome("Operador");
        when(perfis.findByNome("Operador")).thenReturn(perfil);
        service.cadastrarUsuario(new CadastrarUsuarioRequest("Ana", "ana@example.com", "Senha123!"));
        var captor = org.mockito.ArgumentCaptor.forClass(Usuario.class);
        verify(usuarios).save(captor.capture());
        assertNotEquals("Senha123!", captor.getValue().getSenha());
        assertTrue(encoder.matches("Senha123!", captor.getValue().getSenha()));
    }

    @Test
    void cadastroRejeitaEmailDuplicado() {
        when(usuarios.findByEmail("ana@example.com")).thenReturn(Optional.of(new Usuario()));
        assertThrows(EmailJaCadastradoException.class, () ->
                service.cadastrarUsuario(new CadastrarUsuarioRequest("Ana", "ana@example.com", "Senha123!")));
        verify(usuarios, never()).save(any());
    }

    @Test
    void autenticaSenhaCorretaEGeraToken() {
        var perfil = new Perfil();
        perfil.setNome("Operador");
        var usuario = new Usuario();
        usuario.setEmail("ana@example.com");
        usuario.setSenha(encoder.encode("Senha123!"));
        usuario.setPerfil(perfil);
        when(usuarios.findByEmail(usuario.getEmail())).thenReturn(Optional.of(usuario));
        when(tokens.gerarToken(any())).thenReturn("jwt");
        assertEquals("jwt", service.autenticarUsuario(new AutenticarUsuarioRequest(usuario.getEmail(), "Senha123!")).accessToken());
    }

    @Test
    void rejeitaSenhaIncorretaEEmailInexistente() {
        var usuario = new Usuario();
        usuario.setSenha(encoder.encode("Senha123!"));
        when(usuarios.findByEmail("ana@example.com")).thenReturn(Optional.of(usuario));
        assertThrows(BadCredentialsException.class, () -> service.autenticarUsuario(new AutenticarUsuarioRequest("ana@example.com", "errada")));
        assertThrows(BadCredentialsException.class, () -> service.autenticarUsuario(new AutenticarUsuarioRequest("outro@example.com", "Senha123!")));
        verifyNoInteractions(tokens);
    }
}
