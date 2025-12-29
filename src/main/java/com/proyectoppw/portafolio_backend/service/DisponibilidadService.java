package com.proyectoppw.portafolio_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proyectoppw.portafolio_backend.DAO.DisponibilidadRep;
import com.proyectoppw.portafolio_backend.Modelo.Disponibilidad;
import com.proyectoppw.portafolio_backend.Modelo.Programador;

@Service
public class DisponibilidadService {
    private final DisponibilidadRep disponibilidadRepository;

    public DisponibilidadService(DisponibilidadRep disponibilidadRepository) {
        this.disponibilidadRepository = disponibilidadRepository;
    }


    public Disponibilidad guardar(Disponibilidad disponibilidad) {
        return disponibilidadRepository.save(disponibilidad);
    }

    public Optional<Disponibilidad> buscarPorId(Long id) {
        return disponibilidadRepository.findById(id);
    }

    public List<Disponibilidad> listarPorProgramador(Programador programador) {
        return disponibilidadRepository.findByProgramador(programador);
    }

    public List<Disponibilidad> listarPorProgramadorYDia(
            Programador programador,
            String diaSemana
    ) {
        return disponibilidadRepository.findByProgramadorAndDiaSemana(
                programador, diaSemana
        );
    }

    public void eliminar(Long id) {
        disponibilidadRepository.deleteById(id);
    }
}
