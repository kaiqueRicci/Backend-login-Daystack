package dev.kaiquericci.api_todolist_login.controller;

import dev.kaiquericci.api_todolist_login.dto.*;
import dev.kaiquericci.api_todolist_login.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping("cadastrar")
    public ResponseEntity<CadastrarUsuarioResponse> cadastrarUsuario(@Valid @RequestBody CadastrarUsuarioRequest request){
        var response = usuarioService.cadastrarUsuario(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("autenticar")
    public ResponseEntity<AutenticarUsuarioResponse> autenticarUsuario(@Valid @RequestBody AutenticarUsuarioRequest request){
        return ResponseEntity.ok(usuarioService.autenticarUsuario(request));
    }

    @GetMapping("dados")
    public ResponseEntity<DadosUsuarioResponse> consultarDados(Authentication authentication){
        var email = authentication.getName();

        var response = usuarioService.consultarDados(email);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
