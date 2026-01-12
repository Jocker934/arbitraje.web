package com.arbitraje.deportivo.arbitraje_web.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo;        // Liga, Colegio, Empresa, Municipalidad, etc.
    private String logoUrl;     // Logo del aliado
    private String sitioWeb;    // Opcional
    private String descripcion; // Breve info

    public Client() { }

    public Client(String nombre, String tipo, String logoUrl, String sitioWeb, String descripcion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.logoUrl = logoUrl;
        this.sitioWeb = sitioWeb;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}