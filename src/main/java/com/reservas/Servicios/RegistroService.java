package com.reservas.Servicios;

import java.util.List;

import com.reservas.DAOS.RegistroDAO;
import com.reservas.Models.Registro;

import jakarta.persistence.EntityManager;

public class RegistroService {
    EntityManager em;
    RegistroDAO rDAO;
    public RegistroService(EntityManager em){
        this.em = em;
        this.rDAO = new RegistroDAO(em);
    }

    public boolean reservarFecha(Registro registro){
        List<Registro> habs = rDAO.listarHabitacionesOcupadas(registro.getHabitacion());
        for (Registro r : habs) {
            if(r.getEnterTime().isBefore(registro.getEnterTime()) && r.getExitTime().isAfter(registro.getExitTime())){
                return false;
            }
        }

        rDAO.save(registro);
        return true;
    }
}
