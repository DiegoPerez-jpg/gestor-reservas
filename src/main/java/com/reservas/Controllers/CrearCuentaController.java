package com.reservas.Controllers;

import java.security.InvalidParameterException;

import com.reservas.DAOS.ClienteDAO;
import com.reservas.Models.Cliente;
import com.reservas.Servicios.ClienteService;
import com.reservas.Util.Escena;
import com.reservas.Util.JPAUtil;
import com.reservas.Util.SceneManager;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class CrearCuentaController {

    // Todos los elementos con fx:id como privados
    @FXML
    private TextField emailTextView;

    @FXML
    private TextField telefonoTextView;

    @FXML
    private TextField dniTextView;

    @FXML
    private TextField nombreTextView;

    @FXML
    private TextField apellidosTextView;

    @FXML
    private TextField passwordTextView;

    @FXML
    private Button crearButton;

    @FXML
    private Button iniciarSesionButton;

    @FXML
    private Text errorLabel;

    // Método que se llamará al pulsar "Crear"
    @FXML
    private void handleCrearButtonClick() {
        // Tomar los valores de cada TextField
        String email = emailTextView.getText();
        String telefono = telefonoTextView.getText();
        String dni = dniTextView.getText();
        String nombre = nombreTextView.getText();
        String apellidos = apellidosTextView.getText();
        String password = passwordTextView.getText();

        // Aquí tienes todos los datos en variables locales, puedes procesarlos
        System.out.println("Crear cuenta con datos:");
        System.out.println("Email: " + email);
        System.out.println("Telefono: " + telefono);
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Password: " + password);

        // Ejemplo: mostrar error si falta algún campo
        if(email.isEmpty() || telefono.isEmpty() || dni.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Todos los campos son obligatorios");
            errorLabel.setVisible(true);
        } else {
            errorLabel.setVisible(false);
            try {
                new ClienteService(JPAUtil.getEntityManager())
                .crearCuenta(new Cliente.Builder()
                    .DNI(dni)
                    .apellidos(apellidos)
                    .email(email)
                    .nombre(nombre)
                    .password(password)
                    .telefono(Integer.parseInt(telefono))
                    .build()
                );
            SceneManager.changeScene(Escena.SELECCIONAR_HOTEL);
            } catch (InvalidParameterException ex) {
                System.out.println(ex.getMessage());
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            }   
        }
    }

    // Método que se llamará al pulsar "Iniciar Sesion"
    @FXML
    private void handleIniciarSesionButtonClick() {
        System.out.println("Botón de iniciar sesión pulsado");
        SceneManager.changeScene(Escena.INICIAR_SESION);

    }
}
