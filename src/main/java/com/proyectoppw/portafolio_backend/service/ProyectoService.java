package com.proyectoppw.portafolio_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proyectoppw.portafolio_backend.DAO.ProyectoRep;
import com.proyectoppw.portafolio_backend.Modelo.Programador;
import com.proyectoppw.portafolio_backend.Modelo.Proyecto;

@Service
public class ProyectoService {
    private final ProyectoRep proyectoRepository;

    public ProyectoService(ProyectoRep proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    public Proyecto guardar(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    public Optional<Proyecto> buscarPorId(Long id) {
        return proyectoRepository.findById(id);
    }

    public List<Proyecto> listarTodos() {
        return proyectoRepository.findAll();
    }

    public List<Proyecto> listarPorProgramador(Programador programador) {
        return proyectoRepository.findByProgramador(programador);
    }

    public List<Proyecto> listarActivos() {
        return proyectoRepository.findByActivoTrue();
    }

    public void eliminar(Long id) {
        proyectoRepository.deleteById(id);
    }
}
