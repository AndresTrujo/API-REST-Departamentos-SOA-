package com.trujo.propiedades.models;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;

@Entity(name = "mensajes")
public class Mensaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "remitente_id", referencedColumnName = "id")
    @JsonIgnore
    private Usuario remitente;

    @Transient 
    private Long remitente_id;

    @JsonProperty("nombre_remitente")
    public String getNombreRemitente() {
        return remitente != null ? remitente.getNombre() :  null;
    }

    @ManyToOne
    @JoinColumn(name = "destinatario_id", referencedColumnName = "id")
    @JsonIgnore
    private Usuario destinatario;

    @Transient 
    private Long destinatario_id;

    @JsonProperty("nombre_destinatario")
    public String getNombreDestinatario() {
        return destinatario != null ? destinatario.getNombre() :  null;
    }

    @ManyToOne
    @JoinColumn(name = "reservacion_id", referencedColumnName = "id")
    @JsonIgnore
    private Reservacion reservacion;

    @Transient
    private Long reservacion_id;

    @JsonProperty("reservacion_id")
    public Long getReservacionId() {
        return reservacion != null ? reservacion.getId() : null;
    }

    @Column(name = "asunto")
    private String asunto;

    @Column(name = "contenido")
    private String contenido;

    @Column(name = "leido")
    private boolean leido;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_envio")
    private LocalDate fecha_envio;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getRemitente() {
        return remitente;
    }

    public void setRemitente(Usuario remitente) {
        this.remitente = remitente;
    }

    public Long getRemitente_id() {
        return remitente_id;
    }

    public void setRemitente_id(Long remitente_id) {
        this.remitente_id = remitente_id;
    }

    public Usuario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Usuario destinatario) {
        this.destinatario = destinatario;
    }

    public Long getDestinatario_id() {
        return destinatario_id;
    }

    public void setDestinatario_id(Long destinatario_id) {
        this.destinatario_id = destinatario_id;
    }

    public Reservacion getReservacion() {
        return reservacion;
    }

    public void setReservacion(Reservacion reservacion) {
        this.reservacion = reservacion;
    }

    public Long getReservacion_id() {
        return reservacion_id;
    }

    public void setReservacion_id(Long reservacion_id) {
        this.reservacion_id = reservacion_id;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public boolean isLeido() {
        return leido;
    }

    public void setLeido(boolean leido) {
        this.leido = leido;
    }

    public LocalDate getFecha_envio() {
        return fecha_envio;
    }

    public void setFecha_envio(LocalDate fecha_envio) {
        this.fecha_envio = fecha_envio;
    }
    
    
}
