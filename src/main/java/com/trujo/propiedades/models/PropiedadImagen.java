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

@Entity(name = "propiedad_imagenes")
public class PropiedadImagen {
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

    @Column(name = "url_imagen")
    private String url_imagen;

    @Column(name = "orden")
    private  int orden;

    @Column(name = "es_principal")
    private boolean es_principal;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_subida")
    private LocalDateTime fecha_subida;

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

    public String getUrl_imagen() {
        return url_imagen;
    }

    public void setUrl_imagen(String url_imagen) {
        this.url_imagen = url_imagen;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public boolean isEs_principal() {
        return es_principal;
    }

    public void setEs_principal(boolean es_principal) {
        this.es_principal = es_principal;
    }

    public LocalDateTime getFecha_subida() {
        return fecha_subida;
    }

    public void setFecha_subida(LocalDateTime fecha_subida) {
        this.fecha_subida = fecha_subida;
    }

    
}
