package com.reservas.Servicios;

import java.util.List;

import com.reservas.DAOS.ClienteDAO;
import com.reservas.DAOS.HabitacionDAO;
import com.reservas.Models.Habitacion;
import com.reservas.Models.Hotel;

import jakarta.persistence.EntityManager;

public class HabitacionService {
    EntityManager em;
    HabitacionDAO cDAO;
    public HabitacionService(EntityManager em){
        this.em = em;
        this.cDAO = new HabitacionDAO(em);
    }
    public double getPrecioMedioDeHotel(Hotel hotel){
        List<Habitacion> habitaciones = cDAO.listarHabitacionByHotel(hotel);
        return habitaciones.stream().mapToDouble(Habitacion::getPrecio).sum()/habitaciones.size();
    }

}
