package dev.kaiquericci.api_todolist_login.repositories;

import dev.kaiquericci.api_todolist_login.entities.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PerfilRepository extends JpaRepository<Perfil, UUID> {
    Perfil findByNome(String nome);
}
