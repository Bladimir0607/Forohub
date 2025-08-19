package com.foro.forohub.model.repository;

import com.foro.forohub.model.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByCorreo(String correo); // verifica si ya existe el correo;
    Optional<Usuario> findByCorreo(String correo);
}

