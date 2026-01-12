package com.arbitraje.deportivo.arbitraje_web.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "referees")
public class Referee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String telefono;
    private String email;
    private String fotoUrl;

    @Column(length = 500)
    private String experiencia;

    // Relación con Sport (muchos a muchos)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "referee_sport",
            joinColumns = @JoinColumn(name = "referee_id"),
            inverseJoinColumns = @JoinColumn(name = "sport_id")
    )
    private Set<Sport> deportes = new HashSet<>();

    public Referee() {
    }

    public Referee(String nombre, String telefono, String email, String fotoUrl, String experiencia) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.fotoUrl = fotoUrl;
        this.experiencia = experiencia;
    }

    // Getters y Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFotoUrl() { return fotoUrl; }
    public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }

    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String experiencia) { this.experiencia = experiencia; }

    public Set<Sport> getDeportes() { return deportes; }
    public void setDeportes(Set<Sport> deportes) { this.deportes = deportes; }
}
