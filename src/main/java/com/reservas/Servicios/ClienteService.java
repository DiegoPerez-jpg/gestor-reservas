package com.reservas.Servicios;

import java.security.InvalidParameterException;

import com.reservas.DAOS.ClienteDAO;
import com.reservas.Models.Cliente;
import com.reservas.Util.Session;
import com.reservas.Validators.ClienteValidator;

import jakarta.persistence.EntityManager;

public class ClienteService {
    EntityManager em;
    ClienteDAO cDAO;
    public ClienteService(EntityManager em){
        this.em = em;
        this.cDAO = new ClienteDAO(em);
    }


    public void crearCuenta(Cliente cliente) throws InvalidParameterException, IllegalArgumentException{
        ClienteValidator.validar(cliente);
        if(cDAO.existeField("DNI", cliente.getDNI()))
            throw new InvalidParameterException("El dni ya existe");
        if(cDAO.existeField("email", cliente.getEmail()))
            throw new InvalidParameterException("El email ya existe");
        if(cDAO.existeField("telefono", cliente.getTelefono()+""))
            throw new InvalidParameterException("El telefono ya existe");



        cDAO.save(cliente);
        Session.getInstance().setUsuarioActual(cliente);
    }


    public void iniciarSesion(String email, String password) throws InvalidParameterException{
        Cliente cliente = cDAO.searchByEmail(email);
        if (cliente==null)throw new InvalidParameterException("El email no se encuentra registrado");
        if(!cDAO.checkPassword(cliente, password))throw new InvalidParameterException("La contraseña es incorrecta");
        Session.getInstance().setUsuarioActual(cliente);
    }
}
