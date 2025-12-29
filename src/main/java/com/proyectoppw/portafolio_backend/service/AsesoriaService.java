package com.proyectoppw.portafolio_backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proyectoppw.portafolio_backend.DAO.AsesoriaRep;
import com.proyectoppw.portafolio_backend.Modelo.Asesoria;
import com.proyectoppw.portafolio_backend.Modelo.Programador;
import com.proyectoppw.portafolio_backend.Modelo.Usuario;

@Service
public class AsesoriaService {
    private final AsesoriaRep asesoriaRepository;

    public AsesoriaService(AsesoriaRep asesoriaRepository) {
        this.asesoriaRepository = asesoriaRepository;
    }
   public Asesoria crear(Asesoria asesoria) {
        asesoria.setEstado("CREADA");
        return asesoriaRepository.save(asesoria);
    }

    public Asesoria confirmar(Long id) {
        Asesoria a = asesoriaRepository.findById(id).orElseThrow();
        a.setEstado("CONFIRMADA");
        return asesoriaRepository.save(a);
    }

    public List<Asesoria> listarPorEstado(String estado) {
        return asesoriaRepository.findByEstado(estado);
    }
    public Optional<Asesoria> buscarPorId(Long id) {
        return asesoriaRepository.findById(id);
    }

    public List<Asesoria> listarPorProgramador(Programador programador) {
        return asesoriaRepository.findByProgramador(programador);
    }

    public List<Asesoria> listarPorUsuario(Usuario usuario) {
        return asesoriaRepository.findByUsuario(usuario);
    }

    public List<Asesoria> listarPorProgramadorYRango(
            Programador programador,
            LocalDateTime inicio,
            LocalDateTime fin
    ) {
        return asesoriaRepository
                .findByProgramadorAndFechaHoraInicioBetween(
                        programador, inicio, fin
                );
    }

    public void eliminar(Long id) {
        asesoriaRepository.deleteById(id);
    }
}
