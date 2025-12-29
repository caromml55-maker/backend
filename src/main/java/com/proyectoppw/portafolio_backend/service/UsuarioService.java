package com.proyectoppw.portafolio_backend.service;

import com.proyectoppw.portafolio_backend.DAO.UsuarioRep;
import com.proyectoppw.portafolio_backend.Modelo.Usuario;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRep usuarioRepository;

     public UsuarioService(UsuarioRep usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
