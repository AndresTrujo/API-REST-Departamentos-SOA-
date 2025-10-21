package com.trujo.propiedades.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.trujo.propiedades.models.enums.EEstado;
import com.trujo.propiedades.models.enums.EMetodoPago;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;

@Entity(name = "pagos")
public class Pago {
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
    
    @Column(name = "monto")
    private double monto;

    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago")
    private EMetodoPago metodo_pago;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EEstado estado;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_pago")
    private LocalDate fecha_pago;

    @Column(name = "referencia_pago")
    private String referencia_pago;

    @Column(name = "datos_pago")
    private String datos_pago;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_creacion")
    private LocalDateTime fecha_creacion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public EMetodoPago getMetodo_pago() {
        return metodo_pago;
    }

    public void setMetodo_pago(EMetodoPago metodo_pago) {
        this.metodo_pago = metodo_pago;
    }

    public EEstado getEstado() {
        return estado;
    }

    public void setEstado(EEstado estado) {
        this.estado = estado;
    }

    public LocalDate getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(LocalDate fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    public String getReferencia_pago() {
        return referencia_pago;
    }

    public void setReferencia_pago(String referencia_pago) {
        this.referencia_pago = referencia_pago;
    }

    public String getDatos_pago() {
        return datos_pago;
    }

    public void setDatos_pago(String datos_pago) {
        this.datos_pago = datos_pago;
    }

    public LocalDateTime getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(LocalDateTime fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    
}
