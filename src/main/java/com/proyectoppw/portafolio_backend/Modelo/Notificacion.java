package com.proyectoppw.portafolio_backend.Modelo;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "notificaciones")
public class Notificacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "asesoria_id")
  private Asesoria asesoria;

  private String tipo;

  private String destinatario;

  private LocalDateTime fechaProgramada;
  private LocalDateTime fechaEnviada;

  private String estado = "PENDIENTE";

  @Column(length = 500)
  private String detalleError;

   // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public Asesoria getAsesoria() {
        return asesoria;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public LocalDateTime getFechaProgramada() {
        return fechaProgramada;
    }

    public LocalDateTime getFechaEnviada() {
        return fechaEnviada;
    }

    public String getEstado() {
        return estado;
    }

    public String getDetalleError() {
        return detalleError;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setAsesoria(Asesoria asesoria) {
        this.asesoria = asesoria;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public void setFechaProgramada(LocalDateTime fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public void setFechaEnviada(LocalDateTime fechaEnviada) {
        this.fechaEnviada = fechaEnviada;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setDetalleError(String detalleError) {
        this.detalleError = detalleError;
    }

}
