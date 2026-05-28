package com.reservas.Models;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class Registro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="habitacion_id")
    private Habitacion habitacion;
    @ManyToOne
    @JoinColumn(name="cliente_id")
    private Cliente cliente;
    @Column(nullable = false)
    private LocalDateTime enterTime;
    @Column(nullable = false)
    private LocalDateTime exitTime;


   
    public Long getId() {
        return id;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public LocalDateTime getEnterTime() {
        return enterTime;
    }
    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }
    public static class Builder {
        private Habitacion habitacion;
        private Cliente cliente;
        private LocalDateTime enterTime;
        private LocalDateTime exitTime;

        public Builder habitacion(Habitacion habitacion) {
            this.habitacion = habitacion;
            return this;
        }

        public Builder cliente(Cliente cliente) {
            this.cliente = cliente;
            return this;
        }

        public Builder enterTime(LocalDateTime enterTime) {
            this.enterTime = enterTime;
            return this;
        }

        public Builder exitTime(LocalDateTime exitTime) {
            this.exitTime = exitTime;
            return this;
        }

        public Registro build() {
            Registro registro = new Registro();
            registro.habitacion = this.habitacion;
            registro.cliente = this.cliente;
            registro.enterTime = this.enterTime;
            registro.exitTime = this.exitTime;
            return registro;
        }
    }
}
