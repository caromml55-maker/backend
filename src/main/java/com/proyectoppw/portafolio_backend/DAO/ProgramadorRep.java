package com.proyectoppw.portafolio_backend.DAO;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoppw.portafolio_backend.Modelo.Programador;
import com.proyectoppw.portafolio_backend.Modelo.Usuario;

public interface ProgramadorRep extends JpaRepository<Programador, Long>  {
    Optional<Programador> findByUsuario(Usuario usuario);
}
