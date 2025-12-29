package com.proyectoppw.portafolio_backend.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoppw.portafolio_backend.Modelo.Disponibilidad;
import com.proyectoppw.portafolio_backend.Modelo.Programador;

public interface DisponibilidadRep extends JpaRepository<Disponibilidad, Long>   {
    List<Disponibilidad> findByProgramador(Programador programador);

    List<Disponibilidad> findByProgramadorAndDiaSemana(
            Programador programador,
            String diaSemana
    );
}
