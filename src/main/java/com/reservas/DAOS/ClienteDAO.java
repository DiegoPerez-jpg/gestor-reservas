package com.reservas.DAOS;

import java.util.List;

import com.reservas.Models.Cliente;
import com.reservas.Util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;

public class ClienteDAO {
    EntityManager em;
    public ClienteDAO(EntityManager em){this.em = em;}



    public void save(Cliente cliente) {
        try {
            em.getTransaction().begin();  
            em.persist(cliente);         
            em.getTransaction().commit(); 
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); 
            }
            e.printStackTrace();
        }
    }


    public boolean existeField(String field, String value){
        Long count = (Long)em.createQuery("Select count(c) from Cliente c where c."+field+" = :valor")
            .setParameter("valor", value)
            .getSingleResult();
            if (count == 0 ){
                return false;
            }
            return true;
    }

    public Cliente searchByEmail(String email){
        List<Cliente> results = em.createQuery(
        "SELECT c FROM Cliente c WHERE c.email = ?1", Cliente.class)
        .setParameter(1, email)
        .getResultList();
        if(results.isEmpty()) return null;
        return results.get(0);
    }

    public boolean checkPassword(Cliente cliente, String password){
        if(cliente.getPassword().equals(password)){
            return true;
        } else{
            return false;
        }
    }

}
