package com.proyectoppw.portafolio_backend.DAO;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoppw.portafolio_backend.Modelo.Asesoria;
import com.proyectoppw.portafolio_backend.Modelo.Programador;
import com.proyectoppw.portafolio_backend.Modelo.Usuario;

public interface AsesoriaRep extends JpaRepository<Asesoria, Long> {
    List<Asesoria> findByProgramador(Programador programador);

    List<Asesoria> findByUsuario(Usuario usuario);

    List<Asesoria> findByEstado(String estado);

    List<Asesoria> findByProgramadorAndFechaHoraInicioBetween(
            Programador programador,
            LocalDateTime inicio,
            LocalDateTime fin
    );
}
