package com.proyectoppw.portafolio_backend.Modelo;

import java.time.LocalTime;
import jakarta.persistence.*;

@Entity
@Table(name = "disponibilidades")
public class Disponibilidad {
     @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "programador_id", nullable = false)
  private Programador programador;

  private String diaSemana;

  private LocalTime horaInicio;
  private LocalTime horaFin;

  private String modalidad;

  // getters/setters
  
    public Long getId() {
        return id;
    }

    public Programador getProgramador() {
        return programador;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public String getModalidad() {
        return modalidad;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setProgramador(Programador programador) {
        this.programador = programador;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

}
