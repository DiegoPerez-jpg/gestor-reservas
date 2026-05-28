package com.reservas.Controllers;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import com.reservas.DAOS.RegistroDAO;
import com.reservas.Models.Factura;
import com.reservas.Servicios.FacturaService;
import com.reservas.Util.JPAUtil;
import com.reservas.Util.Session;

import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class MisReservasController implements Initializable {

    @FXML
    private ListView<Factura> reservasListView;
    @FXML
    private Button facturaButton;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        facturaButton.setDisable(true);

        facturaButton.setOnAction(event -> {
            Factura facturaSeleccionada = reservasListView.getSelectionModel().getSelectedItem();
            
            if (facturaSeleccionada != null) {
                facturaButton.setDisable(true);
                reservasListView.setDisable(true);

                Task<Boolean> tareaFactura = new Task<Boolean>() {
                    @Override
                    protected Boolean call() throws Exception {
                        return FacturaService.generarFacturaPDF(facturaSeleccionada);
                    }
                };

                tareaFactura.setOnSucceeded(e -> {
                    boolean exito = tareaFactura.getValue();
                    
                    facturaButton.setDisable(false);
                    reservasListView.setDisable(false);
                    
                    if (exito) {
                        mostrarAlerta("Factura Generada", 
                                     "¡Operación completada con éxito!", 
                                     "La factura para el hotel " + facturaSeleccionada.getNombreHotel() + " se ha generado y se abrirá automáticamente.", 
                                     AlertType.INFORMATION);
                    } else {
                        mostrarAlerta("Error de Facturación", 
                                     "No se pudo procesar el PDF", 
                                     "Hubo un problema técnico al generar el documento técnico de la factura.", 
                                     AlertType.ERROR);
                    }
                });

                tareaFactura.setOnFailed(e -> {
                    facturaButton.setDisable(false);
                    reservasListView.setDisable(false);
                    
                    mostrarAlerta("Error Crítico", 
                                 "Error inesperado en el sistema", 
                                 "Ocurrió un fallo grave al procesar la tarea: " + tareaFactura.getException().getMessage(), 
                                 AlertType.ERROR);
                });

                Thread hiloSegundoPlano = new Thread(tareaFactura);
                hiloSegundoPlano.setDaemon(true); 
                hiloSegundoPlano.start();
            }
        });

        List<Factura> facturas = new RegistroDAO(JPAUtil.getEntityManager())
                .listarReservasPorCliente(Session.getInstance().getUsuarioActual())
                .stream()
                .map(Factura::new)
                .toList();

        reservasListView.setItems(FXCollections.observableArrayList(facturas));

        reservasListView.getSelectionModel().selectedItemProperty().addListener((obs, viejoSeleccionado, nuevoSeleccionado) -> {
            facturaButton.setDisable(nuevoSeleccionado == null);
        });

        reservasListView.setCellFactory(param -> new ListCell<Factura>() {
            @Override
            protected void updateItem(Factura item, boolean empty) {
                super.updateItem(item, empty);
                
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    HBox cardContainer = new HBox(15);
                    cardContainer.setStyle("-fx-padding: 10; -fx-background-radius: 5; -fx-alignment: center-left;");
                    
                    VBox infoHotel = new VBox(4);
                    Label lblHotel = new Label(item.getNombreHotel());
                    lblHotel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1E3A8A;");
                    Label lblHabitacion = new Label("Habitación: " + item.getDatosHabitacion());
                    lblHabitacion.setStyle("-fx-font-size: 12px; -fx-text-fill: #4B5563;");
                    infoHotel.getChildren().addAll(lblHotel, lblHabitacion);
                    
                    VBox infoFechas = new VBox(4);
                    Label lblEstancia = new Label("Estancia: " + item.getCantidadNoches() + " noches");
                    lblEstancia.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #374151;");
                    Label lblFechas = new Label(item.getEntrada() + " al " + item.getSalida());
                    lblFechas.setStyle("-fx-font-size: 11px; -fx-text-fill: #6B7280;");
                    infoFechas.getChildren().addAll(lblEstancia, lblFechas);
                    
                    HBox.setHgrow(infoHotel, Priority.ALWAYS);
                    
                    Label lblTotal = new Label(item.getImporteTotal() + " €");
                    lblTotal.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #059669; -fx-padding: 0 10 0 0;");
                    
                    cardContainer.getChildren().addAll(infoHotel, infoFechas, lblTotal);
                    setGraphic(cardContainer);
                }
            }
        });
    }

    private void mostrarAlerta(String titulo, String cabecera, String contenido, AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(cabecera);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}