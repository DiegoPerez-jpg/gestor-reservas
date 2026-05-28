package com.reservas.Controllers;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import com.reservas.DAOS.HotelDAO;
import com.reservas.Models.Hotel;
import com.reservas.Servicios.HabitacionService;
import com.reservas.Util.Escena;
import com.reservas.Util.JPAUtil;
import com.reservas.Util.SceneManager;
import com.reservas.Util.Session;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;

public class HotelSelectorController implements Initializable {

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu primaryMenuButton;

    @FXML
    private Menu terciaryMenuButton;

    @FXML
    private Menu zeroMenuButton;

    @FXML
    private Button checkinButton;

    @FXML
    private ListView<Hotel> hotelesListView;

    @FXML
    private ImageView hotelImageView;
    
    @FXML
    private Text tituloHotelText;
    
    @FXML
    private Text precioMedioText;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Cargar la lista de hoteles desde la base de datos
        List<Hotel> hoteles = new HotelDAO(JPAUtil.getEntityManager()).listarHoteles();
        hotelesListView.setItems(FXCollections.observableArrayList(hoteles));
        
        // Configuración inicial del botón
        checkinButton.setOpacity(0.5);

        // Ocultar componentes de detalle al iniciar (hasta que se seleccione un hotel)
        hotelImageView.setVisible(false);
        tituloHotelText.setVisible(false);
        precioMedioText.setVisible(false);

        // Listener para habilitar visualmente el botón al hacer click en la lista
        hotelesListView.setOnMouseClicked(v -> {
            checkinButton.setOpacity(1);
        });

        // Listener para actualizar los detalles del hotel seleccionado
        hotelesListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) return; // Seguridad por si la selección se vuelve nula

            Hotel hotel = newVal;
            
            // Hacer visibles los componentes del detalle
            hotelImageView.setVisible(true);
            tituloHotelText.setVisible(true);
            precioMedioText.setVisible(true);
            
            // Carga segura de la imagen utilizando recursos del Classpath
            try {
                if (hotel.urlImagen != null && !hotel.urlImagen.isEmpty()) {
                    URL imageURL = getClass().getResource(hotel.urlImagen);
                    if (imageURL != null) {
                        hotelImageView.setImage(new Image(imageURL.toExternalForm()));
                    } else {
                        System.err.println("⚠️ No se encontró el recurso físico en la ruta: " + hotel.urlImagen);
                        hotelImageView.setImage(null); // O meter una imagen por defecto
                    }
                } else {
                    hotelImageView.setImage(null);
                }
            } catch (Exception e) {
                System.err.println("❌ Error al procesar la imagen del hotel: " + e.getMessage());
                hotelImageView.setImage(null);
            }

            // Actualizar la información de textos
            Float precioMedio = (float) new HabitacionService(JPAUtil.getEntityManager()).getPrecioMedioDeHotel(hotel);
            precioMedioText.setText("Precio medio por noche: " + precioMedio + " euros");
            tituloHotelText.setText(hotel.getNombreHotel());
        });

        // Acción del botón Check-In
        checkinButton.setOnMouseClicked(v -> {
            if (checkinButton.getOpacity() == 0.5) return; // Bloquear acción si no hay selección real
            
            Session.getInstance().setHotelActual(hotelesListView.getSelectionModel().getSelectedItem());
            SceneManager.changeScene(Escena.SELECCIONAR_FECHAS);
        });
    }
}