package com.trujo.propiedades.models;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.trujo.propiedades.models.enums.EEstado;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity(name = "reservaciones")
public class Reservacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "propiedad_id", referencedColumnName = "id")
    @JsonIgnore
    private Propiedad propiedad;

    @Transient 
    private Long propiedad_id;

    @JsonProperty("titulo_propiedad")
    public String getTituloPropiedad() {
        return propiedad != null ? propiedad.getTitulo() :  null;
    }

    @ManyToOne
    @JoinColumn(name = "cliente_id", referencedColumnName = "id")
    @JsonIgnore
    private Usuario cliente;

    @Transient 
    private Long cliente_id;

    @JsonProperty("nombre_cliente")
    public String getNombreCliente() {
        return cliente != null ? cliente.getNombre() :  null;
    }

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_entrada")
    private LocalDate fecha_entrada;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_salida")
    private LocalDate fecha_salida;

    @Column(name = "numero_huespedes")
    private int numero_huespedes;

    @Column(name = "precio_total")
    private double precio_total;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EEstado estado;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_reservacion")
    private LocalDate fecha_reservacion;

    @Column(name = "codigo_reserva")
    private String codigo_reserva;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_checkin")
    private LocalDate fecha_checkin;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_checkout")
    private LocalDate fecha_checkout;

    @OneToMany(mappedBy = "reservacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Mensaje> mensajes;

    @OneToMany(mappedBy = "reservacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Pago> pagos;

    @OneToMany(mappedBy = "reservacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Resena> resenas;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Propiedad getPropiedad() {
        return propiedad;
    }

    public void setPropiedad(Propiedad propiedad) {
        this.propiedad = propiedad;
    }

    public Long getPropiedad_id() {
        return propiedad_id;
    }

    public void setPropiedad_id(Long propiedad_id) {
        this.propiedad_id = propiedad_id;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public void setCliente(Usuario cliente) {
        this.cliente = cliente;
    }

    public Long getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(Long cliente_id) {
        this.cliente_id = cliente_id;
    }

    public LocalDate getFecha_entrada() {
        return fecha_entrada;
    }

    public void setFecha_entrada(LocalDate fecha_entrada) {
        this.fecha_entrada = fecha_entrada;
    }

    public LocalDate getFecha_salida() {
        return fecha_salida;
    }

    public void setFecha_salida(LocalDate fecha_salida) {
        this.fecha_salida = fecha_salida;
    }

    public int getNumero_huespedes() {
        return numero_huespedes;
    }

    public void setNumero_huespedes(int numero_huespedes) {
        this.numero_huespedes = numero_huespedes;
    }

    public double getPrecio_total() {
        return precio_total;
    }

    public void setPrecio_total(double precio_total) {
        this.precio_total = precio_total;
    }

    public EEstado getEstado() {
        return estado;
    }

    public void setEstado(EEstado estado) {
        this.estado = estado;
    }

    public LocalDate getFecha_reservacion() {
        return fecha_reservacion;
    }

    public void setFecha_reservacion(LocalDate fecha_reservacion) {
        this.fecha_reservacion = fecha_reservacion;
    }

    public String getCodigo_reserva() {
        return codigo_reserva;
    }

    public void setCodigo_reserva(String codigo_reserva) {
        this.codigo_reserva = codigo_reserva;
    }

    public LocalDate getFecha_checkin() {
        return fecha_checkin;
    }

    public void setFecha_checkin(LocalDate fecha_checkin) {
        this.fecha_checkin = fecha_checkin;
    }

    public LocalDate getFecha_checkout() {
        return fecha_checkout;
    }

    public void setFecha_checkout(LocalDate fecha_checkout) {
        this.fecha_checkout = fecha_checkout;
    }

    
}
