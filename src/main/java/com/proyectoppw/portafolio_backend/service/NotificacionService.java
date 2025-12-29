package com.proyectoppw.portafolio_backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proyectoppw.portafolio_backend.DAO.NotificacionRep;
import com.proyectoppw.portafolio_backend.Modelo.Notificacion;

@Service
public class NotificacionService {
     private final NotificacionRep notificacionRepository;

    public NotificacionService(NotificacionRep notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    public Notificacion crear(Notificacion notificacion) {
        notificacion.setEstado("PENDIENTE");
        notificacion.setFechaProgramada(LocalDateTime.now());
        return notificacionRepository.save(notificacion);
    }

    public Optional<Notificacion> buscarPorId(Long id) {
        return notificacionRepository.findById(id);
    }

    public List<Notificacion> listarPendientes() {
        return notificacionRepository.findByEstado(
                "PENDIENTE"
        );
    }

    public List<Notificacion> listarPorTipo(String tipo) {
        return notificacionRepository.findByTipo(tipo);
    }

    public void marcarComoEnviada(Notificacion notificacion) {
        notificacion.setEstado("ENVIADA");
        notificacion.setFechaEnviada(LocalDateTime.now());
        notificacionRepository.save(notificacion);
    }

    public void eliminar(Long id) {
        notificacionRepository.deleteById(id);
    }
}
