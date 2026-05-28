package com.reservas.DAOS;
import java.util.List;

import com.reservas.Models.Hotel;

import jakarta.persistence.*;


public class HotelDAO {
    EntityManager em;
    public HotelDAO(EntityManager em){this.em = em;}

    public List<Hotel> listarHoteles(){
        Query query = em.createQuery("Select h from Hotel h");
        return query.getResultList();
    }
}
