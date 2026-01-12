package com.arbitraje.deportivo.arbitraje_web.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con Sport
    @ManyToOne
    @JoinColumn(name = "sport_id")
    private Sport deporte;

    private String tipoEvento;
    private LocalDate fechaPartido;
    private LocalTime horaPartido;
    private String lugar;

    // Datos del solicitante
    private String nombreSolicitante;
    private String organizacion;
    private String telefonoSolicitante;
    private String emailSolicitante;

    @Column(length = 500)
    private String mensajeAdicional;

    private String estado; // PENDIENTE, CONFIRMADA, RECHAZADA

    public Booking() {
        this.estado = "PENDIENTE";
    }

    public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public Sport getDeporte() {
    return deporte;
}

public void setDeporte(Sport deporte) {
    this.deporte = deporte;
}

public String getTipoEvento() {
    return tipoEvento;
}

public void setTipoEvento(String tipoEvento) {
    this.tipoEvento = tipoEvento;
}

public LocalDate getFechaPartido() {
    return fechaPartido;
}

public void setFechaPartido(LocalDate fechaPartido) {
    this.fechaPartido = fechaPartido;
}

public LocalTime getHoraPartido() {
    return horaPartido;
}

public void setHoraPartido(LocalTime horaPartido) {
    this.horaPartido = horaPartido;
}

public String getLugar() {
    return lugar;
}

public void setLugar(String lugar) {
    this.lugar = lugar;
}

public String getNombreSolicitante() {
    return nombreSolicitante;
}

public void setNombreSolicitante(String nombreSolicitante) {
    this.nombreSolicitante = nombreSolicitante;
}

public String getOrganizacion() {
    return organizacion;
}

public void setOrganizacion(String organizacion) {
    this.organizacion = organizacion;
}

public String getTelefonoSolicitante() {
    return telefonoSolicitante;
}

public void setTelefonoSolicitante(String telefonoSolicitante) {
    this.telefonoSolicitante = telefonoSolicitante;
}

public String getEmailSolicitante() {
    return emailSolicitante;
}

public void setEmailSolicitante(String emailSolicitante) {
    this.emailSolicitante = emailSolicitante;
}

public String getMensajeAdicional() {
    return mensajeAdicional;
}

public void setMensajeAdicional(String mensajeAdicional) {
    this.mensajeAdicional = mensajeAdicional;
}

public String getEstado() {
    return estado;
}

public void setEstado(String estado) {
    this.estado = estado;
}


}