package com.reservas.Controllers;

import java.net.URL;
import java.util.ResourceBundle;

import com.reservas.Util.Escena;
import com.reservas.Util.HelpManager;
import com.reservas.Util.SceneManager;
import com.reservas.Util.Session;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Menu;
import javax.help.HelpSet;
import javax.help.HelpSetException;
import javax.help.HelpBroker;
public class HeaderController implements Initializable{
    @FXML
    private Menu nombreUsuarioMenu;
    public void initialize(URL location, ResourceBundle resources){
        nombreUsuarioMenu.setText(Session.getInstance().getUsuarioActual().getNombre());
    }
    @FXML
    private void handlePrimaryButtonMenu() {
        SceneManager.changeScene(Escena.SELECCIONAR_HOTEL);
    }
    @FXML
    private void handleSecondaryButtonMenu() {
        SceneManager.changeScene(Escena.REVISAR_RESERVA);
    }
    @FXML
    private void handleTerciaryButtonMenu() {
        SceneManager.changeScene(Escena.INICIAR_SESION);
    }
    @FXML
    private void handleHelp(){
        HelpManager.mostrarAyuda();
        
    }
}
