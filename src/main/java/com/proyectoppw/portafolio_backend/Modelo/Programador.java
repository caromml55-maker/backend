package com.proyectoppw.portafolio_backend.Modelo;

import java.util.ArrayList;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "programadores")
public class Programador {
     @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private String displayName;
    private String especialidad;

    @Column(length = 1000)
    private String descripcion;

    private String photoUrl;
    private String github;
    private String linkedin;
    private String portafolio;

    @OneToMany(mappedBy = "programador", fetch = FetchType.LAZY)
    private List<Proyecto> proyectos = new ArrayList<>();

    @OneToMany(mappedBy = "programador", fetch = FetchType.LAZY)
    private List<Disponibilidad> disponibilidades = new ArrayList<>();

      // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public String getGithub() {
        return github;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public String getPortafolio() {
        return portafolio;
    }

    public List<Proyecto> getProyectos() {
        return proyectos;
    }

    public List<Disponibilidad> getDisponibilidades() {
        return disponibilidades;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }

    public void setPortafolio(String portafolio) {
        this.portafolio = portafolio;
    }

    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

    public void setDisponibilidades(List<Disponibilidad> disponibilidades) {
        this.disponibilidades = disponibilidades;
    }
}
