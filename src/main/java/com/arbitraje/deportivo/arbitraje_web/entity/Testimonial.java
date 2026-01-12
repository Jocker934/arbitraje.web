package com.arbitraje.deportivo.arbitraje_web.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "testimonials")
public class Testimonial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreContacto;
    private String cargoContacto;

    @Column(length = 500)
    private String comentario;

    private LocalDate fechaServicio;
    private String deporte; // fútbol, vóley, básquet

    // Relación con Client
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client cliente;

    public Testimonial() { }

    public Testimonial(String nombreContacto, String cargoContacto, String comentario, LocalDate fechaServicio, String deporte, Client cliente) {
        this.nombreContacto = nombreContacto;
        this.cargoContacto = cargoContacto;
        this.comentario = comentario;
        this.fechaServicio = fechaServicio;
        this.deporte = deporte;
        this.cliente = cliente;
    }

    // Getters y Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreContacto() { return nombreContacto; }
    public void setNombreContacto(String nombreContacto) { this.nombreContacto = nombreContacto; }

    public String getCargoContacto() { return cargoContacto; }
    public void setCargoContacto(String cargoContacto) { this.cargoContacto = cargoContacto; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public LocalDate getFechaServicio() { return fechaServicio; }
    public void setFechaServicio(LocalDate fechaServicio) { this.fechaServicio = fechaServicio; }

    public String getDeporte() { return deporte; }
    public void setDeporte(String deporte) { this.deporte = deporte; }

    public Client getCliente() { return cliente; }
    public void setCliente(Client cliente) { this.cliente = cliente; }
}
