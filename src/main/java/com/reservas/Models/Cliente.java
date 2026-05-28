package com.reservas.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "Clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellidos;

    @Column(nullable = false)
    private String DNI;

    @Column(nullable = false)
    private int telefono;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    public Cliente(){}

    public String getApellidos() {
        return apellidos;
    }
    public String getDNI() {
        return DNI;
    }
    public String getEmail() {
        return email;
    }
    public Long getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public int getTelefono() {
        return telefono;
    }


    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public void setDNI(String dNI) {
        DNI = dNI;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return getNombre() + " "+ getApellidos() + " con DNI: " + getDNI();
    }

    public static class Builder {
        private String nombre;
        private String apellidos;
        private String DNI;
        private int telefono;
        private String email;
        private String password;

        public Builder() {}

        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder apellidos(String apellidos) {
            this.apellidos = apellidos;
            return this;
        }

        public Builder DNI(String DNI) {
            this.DNI = DNI;
            return this;
        }

        public Builder telefono(int telefono) {
            this.telefono = telefono;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Cliente build() {
            Cliente cliente = new Cliente();
            cliente.setNombre(this.nombre);
            cliente.setApellidos(this.apellidos);
            cliente.setDNI(this.DNI);
            cliente.setTelefono(this.telefono);
            cliente.setEmail(this.email);
            cliente.setPassword(this.password);
            return cliente;
        }
    }
}
