package com.reservas.Util;

public enum Escena {
    CREAR_CUENTA("crearSesion.fxml"),
    INICIAR_SESION("iniciarSesion.fxml"),
    SELECCIONAR_HOTEL("primary.fxml"),
    SELECCIONAR_FECHAS("secondary.fxml"),
    REVISAR_RESERVA("terciary.fxml");

    private final String path;

    Escena(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}

