package com.reservas.Util;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage primaryStage;

    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

  public static void changeScene(String fxmlName) {
    try {
        String path = "/com/reservas/views/" + fxmlName;
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(path));

        if(loader.getLocation() == null) {
            System.out.println("hola"+ path);
            throw new RuntimeException("FXML no encontrado: " + path);
        }

        Parent root = loader.load();
        Scene scene = new Scene(root);

        // 👇 DETECTAR F1
        scene.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.F1) {
                HelpManager.mostrarAyuda();
            }
        });

        primaryStage.setScene(scene);
        primaryStage.show();

    } catch (IOException e) {
        e.printStackTrace();
    }
}

    public static void changeScene(Escena escena) {
        changeScene(escena.getPath());
    }

    public static <T> T getController(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            loader.load();
            return loader.getController();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
