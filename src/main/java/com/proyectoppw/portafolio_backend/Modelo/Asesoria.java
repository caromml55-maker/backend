package com.proyectoppw.portafolio_backend.Modelo;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "asesorias")
public class Asesoria {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "programador_id", nullable = false)
  private Programador programador;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "usuario_id", nullable = false)
  private Usuario usuario;

  private LocalDateTime fechaHoraInicio;
  private LocalDateTime fechaHoraFin;

  private String modalidad;

  private String estado = "CREADA";

  private String tema;

  @Column(length = 1000)
  private String observaciones;

   // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public Programador getProgramador() {
        return programador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public String getModalidad() {
        return modalidad;
    }

    public String getEstado() {
        return estado;
    }

    public String getTema() {
        return tema;
    }

    public String getObservaciones() {
        return observaciones;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setProgramador(Programador programador) {
        this.programador = programador;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

}
