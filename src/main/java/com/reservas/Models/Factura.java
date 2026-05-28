package com.reservas.Models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class Factura {
    
    public String datosHuesped;
    public String datosHabitacion;
    public LocalDate entrada;
    public LocalDate salida;
    public long cantidadNoches;
    public BigDecimal precioNoche;
    public BigDecimal importeTotal;
    public String nombreHotel;

    public Factura() {
    }

    public Factura(Registro reg) {
        if (reg == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo para generar la factura.");
        }
        
        this.datosHuesped = reg.getCliente() != null ? reg.getCliente().toString() : "Cliente no especificado";
        this.datosHabitacion = reg.getHabitacion() != null ? reg.getHabitacion().toString() : "Habitación no especificada";
        
        this.entrada = reg.getEnterTime().toLocalDate();
        this.salida = reg.getExitTime().toLocalDate();
        
        this.cantidadNoches = ChronoUnit.DAYS.between(this.entrada, this.salida);
        if (this.cantidadNoches <= 0) {
            this.cantidadNoches = 1; 
        }

        this.precioNoche = BigDecimal.valueOf(reg.getHabitacion().getPrecio());
        this.importeTotal = this.precioNoche.multiply(BigDecimal.valueOf(this.cantidadNoches));
        
        this.nombreHotel = reg.getHabitacion().getHotel() != null ? reg.getHabitacion().getHotel().toString() : "Hotel Default";
    }


    public String getDatosHuesped() { return datosHuesped; }
    public void setDatosHuesped(String datosHuesped) { this.datosHuesped = datosHuesped; }

    public String getDatosHabitacion() { return datosHabitacion; }
    public void setDatosHabitacion(String datosHabitacion) { this.datosHabitacion = datosHabitacion; }

    public LocalDate getEntrada() { return entrada; }
    public void setEntrada(LocalDate entrada) { this.entrada = entrada; }

    public LocalDate getSalida() { return salida; }
    public void setSalida(LocalDate salida) { this.salida = salida; }

    public long getCantidadNoches() { return cantidadNoches; }
    public void setCantidadNoches(long cantidadNoches) { this.cantidadNoches = cantidadNoches; }

    public BigDecimal getPrecioNoche() { return precioNoche; }
    public void setPrecioNoche(BigDecimal precioNoche) { this.precioNoche = precioNoche; }

    public BigDecimal getImporteTotal() { return importeTotal; }
    public void setImporteTotal(BigDecimal importeTotal) { this.importeTotal = importeTotal; }

    public String getNombreHotel() { return nombreHotel; }
    public void setNombreHotel(String nombreHotel) { this.nombreHotel = nombreHotel; }

    @Override
    public String toString() {
        return String.format("Factura [Hotel: %s | Huésped: %s | Total: %s€]", 
                nombreHotel, datosHuesped, importeTotal);
    }
}