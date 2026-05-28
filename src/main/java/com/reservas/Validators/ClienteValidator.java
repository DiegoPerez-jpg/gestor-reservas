package com.reservas.Validators;

import com.reservas.Models.Cliente;

public class ClienteValidator {

    public static void validar(Cliente c) throws IllegalArgumentException {
        if (c == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }

        validarNombre(c.getNombre());
        validarApellidos(c.getApellidos());
        validarDNI(c.getDNI());
        validarTelefono(c.getTelefono());
        validarEmail(c.getEmail());
        validarPassword(c.getPassword());
    }

    private static void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty() || 
            !nombre.trim().matches("^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(\\s[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)*$")) {
            throw new IllegalArgumentException(
                "El nombre debe empezar por mayúscula, contener solo letras y no terminar en espacios."
            );
        }
    }

    private static void validarApellidos(String apellidos) {
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Los apellidos no pueden estar vacíos.");
        }

        // Expresión regular que obliga a tener al menos dos palabras, cada una iniciando en Mayúscula
        String regexApellidos = "^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(\\s[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)+$";

        if (!apellidos.trim().matches(regexApellidos)) {
            throw new IllegalArgumentException(
                "Los apellidos deben ser al menos dos palabras y empezar por mayúscula. Ej: García López."
            );
        }
    }

    private static void validarDNI(String dni) {
        if (dni == null) {
            throw new IllegalArgumentException("El DNI no puede ser nulo o vacío.");
        }

        String dniUpper = dni.trim().toUpperCase();

        if (!dniUpper.matches("^[0-9]{8}[A-Z]$")) {
            throw new IllegalArgumentException(
                "El DNI debe tener un formato válido: 8 números y una letra. Ej: 12345678A."
            );
        }

        String numeroStr = dniUpper.substring(0, 8);
        char letraProporcionada = dniUpper.charAt(8);
        String letrasValidas = "TRWAGMYFPDXBNJZSQVHLCKE";
        
        int numeroInt = Integer.parseInt(numeroStr);
        char letraCorrecta = letrasValidas.charAt(numeroInt % 23);

        if (letraProporcionada != letraCorrecta) {
            throw new IllegalArgumentException(
                "La letra del DNI no es válida para el número introducido."
            );
        }
    }

    private static void validarTelefono(int telefono) {
        String telefonoStr = String.valueOf(telefono);

        if (!telefonoStr.matches("^[6789]\\d{8}$")) {
            throw new IllegalArgumentException(
                "El teléfono debe ser un número válido de 9 dígitos (empezando por 6, 7, 8 o 9)."
            );
        }
    }

    private static void validarEmail(String email) {
        if (email == null || 
            !email.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
            throw new IllegalArgumentException(
                "El email no tiene un formato válido. Ej: usuario@dominio.com"
            );
        }
    }

    private static void validarPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía.");
        }

        if (password.length() < 8) {
            throw new IllegalArgumentException(
                "La contraseña debe tener al menos 8 caracteres."
            );
        }

        if (!password.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException(
                "La contraseña debe contener al menos una mayúscula."
            );
        }

        if (!password.matches(".*[a-z].*")) {
            throw new IllegalArgumentException(
                "La contraseña debe contener al menos una minúscula."
            );
        }

        if (!password.matches(".*\\d.*")) {
            throw new IllegalArgumentException(
                "La contraseña debe contener al menos un número."
            );
        }

        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
            throw new IllegalArgumentException(
                "La contraseña debe contener al menos un carácter especial."
            );
        }
    }
}