package com.reservas.Controllers;

import java.net.URL;
import java.util.ResourceBundle;

import com.reservas.Servicios.ClienteService;
import com.reservas.Util.Escena;
import com.reservas.Util.JPAUtil;
import com.reservas.Util.SceneManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField; // Añadido para dar soporte al enmascaramiento de contraseña
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class IniciarSesionController implements Initializable {

    @FXML
    private TextField emailTextView;

    @FXML
    private PasswordField passwordTextView; // Cambiado a PasswordField para coincidir con el FXML

    @FXML
    private Button iniciarButton;

    @FXML
    private Button crearCuentaButton;

    @FXML
    private Text errorLabel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }

    @FXML
    private void handleIniciarButtonClick(ActionEvent event) {
        String email = emailTextView.getText() != null ? emailTextView.getText().trim() : "";
        String password = passwordTextView.getText();

        System.out.println("Iniciar sesión con:");
        System.out.println("Email: " + email);

        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Email y contraseña son obligatorios");
            errorLabel.setVisible(true);
        } else {
            errorLabel.setVisible(false);
            try {
                // Instanciación del servicio y persistencia mediante el EntityManager
                new ClienteService(JPAUtil.getEntityManager()).iniciarSesion(email, password);
                
                // Cambio de escena dinámico controlado por el SceneManager
                SceneManager.changeScene(Escena.SELECCIONAR_HOTEL);
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            }
        }
    }

    @FXML
    private void handleCrearCuentaButtonClick(ActionEvent event) {
        System.out.println("Redirigir a crear cuenta");
        SceneManager.changeScene(Escena.CREAR_CUENTA);
    }

    public IniciarSesionController() {}
}