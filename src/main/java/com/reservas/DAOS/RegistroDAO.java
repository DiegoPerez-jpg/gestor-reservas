package com.reservas.DAOS;
import java.util.List;

import com.reservas.Models.Habitacion;
import com.reservas.Models.Registro;
import com.reservas.Models.Cliente;
import com.reservas.Models.Factura;

import jakarta.persistence.*;
public class RegistroDAO {
    EntityManager em;
    public RegistroDAO(EntityManager em){this.em = em;}
    public List<Registro> listarHabitacionesOcupadas(Habitacion hab){
        Query query = em.createQuery("Select r from Registro r WHERE r.habitacion = ?1");
        query = query.setParameter(1,hab);
        return query.getResultList();
    }

    public void save(Registro registro) {
        try {
            em.getTransaction().begin();  
            em.persist(registro);         
            em.getTransaction().commit(); 
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); 
            }
            e.printStackTrace();
        }
    }

    public List<Registro> listarReservasPorCliente(Cliente cliente){
        Query query = em.createQuery("Select r from Registro r WHERE r.cliente = ?1");
        query = query.setParameter(1,cliente);
        return query.getResultList();
    }

    public Factura getFactura(Registro registro){
        return new Factura(registro);
    }
}
