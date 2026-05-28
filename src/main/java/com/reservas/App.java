package com.reservas;

import java.util.logging.Level;
import java.util.logging.Logger;

import com.reservas.Util.DataSeeder;
import com.reservas.Util.Escena;
import com.reservas.Util.SceneManager;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        DataSeeder.seedData();

        SceneManager.setStage(stage);

        stage.setTitle("Gestión reservas");

        SceneManager.changeScene(Escena.INICIAR_SESION);
    }

    public static void main(String[] args) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        launch();
    }
}