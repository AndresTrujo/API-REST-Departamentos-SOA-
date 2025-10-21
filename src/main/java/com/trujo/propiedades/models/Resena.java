package com.trujo.propiedades.models;

import java.time.LocalDateTime;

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

@Entity(name = "resenas")
public class Resena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    @Column(name = "calificacion_limpieza")
    private int calificacion_limpieza;

    @Column(name = "calificacion_ubicacion")
    private int calificacion_ubicacion;

    @Column(name = "calificacion_comunicacion")
    private int calificacion_comunicacion;

    @Column(name = "calificacion_general")
    private int calificacion_general;

    @Column(name = "comentario")
    private String comentario;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_resena")
    private LocalDateTime fecha_resena;

    @Column(name = "respuesta_propietario")
    private String respuesta_propietario;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_respuesta")
    private LocalDateTime fecha_respuesta;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
