package com.proyectoppw.portafolio_backend.DAO;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoppw.portafolio_backend.Modelo.Notificacion;

public interface NotificacionRep extends JpaRepository<Notificacion, Long> {
    List<Notificacion> findByEstado(String estado);

    List<Notificacion> findByTipo(String tipo);
}
