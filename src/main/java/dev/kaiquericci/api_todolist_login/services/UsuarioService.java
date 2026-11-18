package dev.kaiquericci.api_todolist_login.services;

import dev.kaiquericci.api_todolist_login.dto.*;
import dev.kaiquericci.api_todolist_login.entities.Perfil;
import dev.kaiquericci.api_todolist_login.entities.Usuario;
import dev.kaiquericci.api_todolist_login.exceptions.EmailJaCadastradoException;
import dev.kaiquericci.api_todolist_login.repositories.PerfilRepository;
import dev.kaiquericci.api_todolist_login.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import dev.kaiquericci.api_todolist_login.config.TokenProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;

    @Transactional
    public CadastrarUsuarioResponse cadastrarUsuario(CadastrarUsuarioRequest request){
        var usarioJaExiste = usuarioRepository.findByEmail(request.email());

        if(usarioJaExiste.isPresent()){
            throw new EmailJaCadastradoException("Email já cadastrado para outro Usuário.");
        }
        var usuario = toEntity(request);
        usuarioRepository.save(usuario);
        return toCadastrarUsuarioResponse(usuario);
    }

    private Usuario toEntity(CadastrarUsuarioRequest request){
        Usuario usuario = new Usuario();
        var perfil = perfilRepository.findByNome("Operador");
        if (perfil == null){
            perfil = new Perfil();
            perfil.setNome("Operador");
            perfilRepository.save(perfil);
        }
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        usuario.setDataHoraCriacao(LocalDateTime.now());
        usuario.setPerfil(perfil);
        return usuario;
    }

    private CadastrarUsuarioResponse toCadastrarUsuarioResponse(Usuario usuario){
        return new CadastrarUsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getDataHoraCriacao(),
                usuario.getPerfil().getNome()
        );
    }


    @Transactional(readOnly = true)
    public AutenticarUsuarioResponse autenticarUsuario(AutenticarUsuarioRequest request){
        var usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new BadCredentialsException("Email ou senha inválidos."));
        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new BadCredentialsException("Email ou senha inválidos.");
        }
        var authentication = new UsernamePasswordAuthenticationToken(usuario, null, List.of());
        var token = tokenProvider.gerarToken(authentication);
        return new AutenticarUsuarioResponse(
                "Autenticação realizada com sucesso.",
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil().getNome(),
                LocalDateTime.now(),
                token
        );
    }

    public DadosUsuarioResponse consultarDados(String email){
        var usuario = usuarioRepository.findByEmail(email).orElseThrow(
                () -> new BadCredentialsException("Email ou senha inválidos."));

        return toDadosResponse(usuario);
    }

    private DadosUsuarioResponse toDadosResponse(Usuario usuario){
        return new DadosUsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil().getNome(),
                usuario.getDataHoraCriacao()
        );
    }

}
