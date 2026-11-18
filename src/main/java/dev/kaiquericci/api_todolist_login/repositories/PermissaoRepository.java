package dev.kaiquericci.api_todolist_login.repositories;

import dev.kaiquericci.api_todolist_login.entities.Permissao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PermissaoRepository extends JpaRepository<Permissao, UUID> {
}
