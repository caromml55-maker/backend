package com.proyectoppw.portafolio_backend.DAO;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoppw.portafolio_backend.Modelo.Programador;
import com.proyectoppw.portafolio_backend.Modelo.Proyecto;

public interface ProyectoRep extends JpaRepository<Proyecto, Long> {
    List<Proyecto> findByProgramador(Programador programador);

    List<Proyecto> findByActivoTrue();
}
