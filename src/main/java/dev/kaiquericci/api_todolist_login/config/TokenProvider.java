package dev.kaiquericci.api_todolist_login.config;

import dev.kaiquericci.api_todolist_login.dto.DadosToken;
import dev.kaiquericci.api_todolist_login.entities.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class TokenProvider {
    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private Long expiration;

    public String gerarToken(Authentication authentication){
        Usuario usuario = (Usuario) authentication.getPrincipal();

        assert usuario != null;
        return buildToken(usuario.getEmail(), usuario.getPerfil().getNome());

    }

    private String buildToken(String username, String perfil){
        Date agora = new Date();
        Date expiracao = new Date(
                agora.getTime() + expiration
        );
        return Jwts.builder()
                .subject(username)
                .claim("perfil", perfil)
                .issuedAt(agora)
                .expiration(expiracao)
                .signWith(getSigninKey())
                .compact();
    }

    private SecretKey getSigninKey(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public boolean isValidToken(String token){

        try {
            getClaims(token);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    private Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith(getSigninKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public DadosToken getUsernameAndPerfil(String token){
        Claims claims = getClaims(token);
        String username = claims.getSubject();
        String perfil = claims.get("perfil", String.class);

        return new DadosToken(
                username,
                perfil
        );
    }
}
