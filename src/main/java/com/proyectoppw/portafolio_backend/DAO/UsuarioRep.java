package com.proyectoppw.portafolio_backend.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoppw.portafolio_backend.Modelo.Usuario;

import java.util.Optional;

public interface UsuarioRep extends JpaRepository<Usuario,Long> {
    Optional<Usuario> findByEmail(String email);
}
