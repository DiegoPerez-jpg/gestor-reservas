package com.reservas.DAOS;
import java.util.List;

import com.reservas.Models.Habitacion;
import com.reservas.Models.Hotel;
import com.reservas.Models.Registro;

import jakarta.persistence.*;

public class HabitacionDAO {
    EntityManager em;
    public HabitacionDAO(EntityManager em){this.em = em;}



    public List<Habitacion> listarHabitacionByHotel(Hotel hotel){
        Query query = em.createQuery("Select h from Habitacion h WHERE h.hotel = ?1");
        query = query.setParameter(1,hotel);
        return query.getResultList();
    }

    
}
