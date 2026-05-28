package com.reservas.Models;
import jakarta.persistence.*;


@Entity
@Table(name = "Habitaciones")
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="hotel_id")
    private Hotel hotel;

    @Column(nullable = false)
    private Float precio;

    public Habitacion(){}

    public Long getId() {
        return id;
    }
    public Float getPrecio() {
        return precio;
    }
    public Hotel getHotel() {
        return hotel;
    }
    @Override
    public String toString() {
        return precio+" euros";
    }
}
