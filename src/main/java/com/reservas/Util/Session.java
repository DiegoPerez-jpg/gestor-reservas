package com.reservas.Util;

import com.reservas.Models.Cliente;
import com.reservas.Models.Hotel;

public class Session {
    private static Session instance;  
    private Cliente usuarioActual;
    private Hotel hotelActual;
    private Session() {} 

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    public Cliente getUsuarioActual() {
        return usuarioActual;
    }

    public void setUsuarioActual(Cliente usuarioActual) {
        this.usuarioActual = usuarioActual;
    }

    public void logout() {
        this.usuarioActual = null;
    }

    public void setHotelActual(Hotel hotelActual) {
        this.hotelActual = hotelActual;
    }

    public Hotel getHotelActual() {
        return hotelActual;
    }
}
