package com.proyectoppw.portafolio_backend.service;

import java.util.List;
import java.util.Optional;

import com.proyectoppw.portafolio_backend.DAO.ProgramadorRep;
import com.proyectoppw.portafolio_backend.Modelo.Programador;
import com.proyectoppw.portafolio_backend.Modelo.Usuario;
import org.springframework.stereotype.Service;

@Service
public class ProgramadorService {
     private final ProgramadorRep programadorRepository;

    public ProgramadorService(ProgramadorRep programadorRepository) {
        this.programadorRepository = programadorRepository;
    }


    public Programador guardar(Programador programador) {
        return programadorRepository.save(programador);
    }

    public Optional<Programador> buscarPorId(Long id) {
        return programadorRepository.findById(id);
    }

    public Optional<Programador> buscarPorUsuario(Usuario usuario) {
        return programadorRepository.findByUsuario(usuario);
    }

    public List<Programador> listarTodos() {
        return programadorRepository.findAll();
    }

    public void eliminar(Long id) {
        programadorRepository.deleteById(id);
    }
}
