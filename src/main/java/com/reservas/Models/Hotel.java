package com.reservas.Models;

import jakarta.persistence.*;


@Entity
@Table(name="Hoteles")
public class Hotel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreHotel;

    public String urlImagen;

    public Hotel() {}

    public Long getId() {
        return id;
    }
    public String getNombreHotel() {
        return nombreHotel;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setNombreHotel(String nombreHotel) {
        this.nombreHotel = nombreHotel;
    }

    @Override
    public String toString() {
        return nombreHotel;
    }

}
