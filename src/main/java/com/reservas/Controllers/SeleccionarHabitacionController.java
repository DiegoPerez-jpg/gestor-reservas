package com.reservas.Controllers;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import org.hibernate.type.descriptor.java.LocalDateTimeJavaType;

import com.reservas.DAOS.HabitacionDAO;
import com.reservas.DAOS.RegistroDAO;
import com.reservas.Models.Habitacion;
import com.reservas.Models.Registro;
import com.reservas.Servicios.RegistroService;
import com.reservas.Util.Escena;
import com.reservas.Util.JPAUtil;
import com.reservas.Util.SceneManager;
import com.reservas.Util.Session;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SeleccionarHabitacionController implements Initializable {

    // Menús
    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu primaryMenuButton;

    @FXML
    private Menu terciaryMenuButton;

    @FXML
    private Menu zeroMenuButton;

    // Botones
    @FXML
    private Button reservarButton;
    // Grid y VBox
    @FXML
    private GridPane calendarioGridPanel;
    @FXML
    private VBox habitacionesVBox;
    // ComboBoxes
    @FXML
    private ComboBox<String> monthsComboBox;
    @FXML
    private ComboBox<String> yearsComboBox;
    public LocalDateTime primeraFecha;   
    public LocalDateTime segundaFecha;
    private Map<LocalDateTime, Button> botonesPorFecha = new HashMap<>();
    private List<Registro> fechasOcupadas;
    @FXML
    private Text diasSeleccionadosText;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupComboBox();
        setupMonthYearComboBoxes();
        actualizarFechas((Habitacion)habitacionesVBox.getChildren().getFirst().getUserData());
        setupLabelCalendar();
        reservarButton.setOpacity(0.5);
        reservarButton.setOnMouseClicked(v->{
            if (reservarButton.getOpacity()==0.5) {
                return;
            }
            reservar();
            
        });
    }

    private void actualizarFechas(Habitacion h){
        fechasOcupadas=new RegistroDAO(JPAUtil.getEntityManager()).listarHabitacionesOcupadas(h);
        int año = Integer.parseInt(yearsComboBox.getSelectionModel().getSelectedItem());
        int mes = monthsComboBox.getSelectionModel().getSelectedIndex() + 1;
        int totalDays = YearMonth.of(año, mes).lengthOfMonth();
        primeraFecha = null;
        segundaFecha = null;
        repintarCalendario(año,mes,totalDays);
    }


    private void setupComboBox(){
        ToggleGroup grupo = new ToggleGroup();

        List<RadioButton> radios = new HabitacionDAO(JPAUtil.getEntityManager())
                .listarHabitacionByHotel(Session.getInstance().getHotelActual())
                .stream()
                .map(h -> {
                    RadioButton rb = new RadioButton("Habitación " + h.getId() + " - $" + h.getPrecio());
                    rb.setToggleGroup(grupo);
                    rb.setUserData(h); 
                    rb.setOnMouseClicked(v->actualizarFechas(h));
                    return rb;
                })
                .collect(Collectors.toList());

        // Agregar todos al VBox
        radios.forEach(r -> habitacionesVBox.getChildren().add(r));

        // Seleccionar automáticamente el primero si existe
        if (!radios.isEmpty()) {
            radios.get(0).setSelected(true);
        }
    }

    private void setupMonthYearComboBoxes() {
        // Limpiar cualquier dato previo
        monthsComboBox.getItems().clear();
        yearsComboBox.getItems().clear();

        // Meses
        String[] meses = { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" };
        monthsComboBox.getItems().addAll(meses);

        // Años: desde el actual hasta 10 años adelante
        int añoActual = java.time.Year.now().getValue();
        for (int i = 0; i <= 10; i++) {
            yearsComboBox.getItems().add(String.valueOf(añoActual + i));
        }

        // Seleccionar por defecto el primer mes y el año actual
        monthsComboBox.getSelectionModel().select(0);
        yearsComboBox.getSelectionModel().select(0);

        monthsComboBox.setOnAction(v->{
            setupLabelCalendar();
        });
        yearsComboBox.setOnAction(v->{
            setupLabelCalendar();
        });
    }

    private void mouseFunctionOnCalendar(MouseEvent v, int año, int mes, int currentDay, int totalDays, Button b, List<Registro> fechasOcupadas){
        LocalDateTime selected = LocalDateTime.of(año, mes, currentDay, 0, 0);

        // Ignorar fechas ocupadas
        if(b.getStyle().equals("-fx-background-color: black;")) return;

        if(v.getButton() == MouseButton.PRIMARY){
            // Deseleccionar si es la misma fecha
            if(primeraFecha != null && primeraFecha.equals(selected)) {
                primeraFecha = null;
            } else {
                if(segundaFecha==null){
                    primeraFecha=selected;
                } else {
                    // Solo seleccionar si no hay conflicto con fechas ocupadas
                    boolean conflict = fechasOcupadas.stream()
                                    .anyMatch(r -> estaEntreEnIcluido(r.getEnterTime(), selected, segundaFecha));
                    primeraFecha = selected;
                    if(!conflict) {
                        if(primeraFecha.isAfter(segundaFecha)){
                            segundaFecha=null;
                        }
                    } else {
                        segundaFecha=null;
                    }
                }

                
            }
        }

        if(v.getButton() == MouseButton.SECONDARY){
            if(segundaFecha != null && segundaFecha.equals(selected)) {
                segundaFecha = null;
            } else {
                if(primeraFecha==null){
                    segundaFecha=selected;
                } else {
                    boolean conflict = fechasOcupadas.stream()
                                .anyMatch(r -> estaEntreEnIcluido(r.getEnterTime(), primeraFecha, selected));
                    segundaFecha = selected;
                    if(!conflict) {
                        if(segundaFecha.isBefore(primeraFecha)){
                            primeraFecha=null;
                        }
                    } else {
                        primeraFecha=null;
                    }
                }
                
            }
        }

        repintarCalendario(año, mes, totalDays);
    }


    private void setupLabelCalendar() {
        int año = Integer.parseInt(yearsComboBox.getSelectionModel().getSelectedItem());
        int mes = monthsComboBox.getSelectionModel().getSelectedIndex() + 1;
        int day = 1;
        int totalDays = YearMonth.of(año, mes).lengthOfMonth();
        
        // Limpiar Grid y mapa
        calendarioGridPanel.getChildren().clear();
        botonesPorFecha.clear();

        for (int row = 0; day <= totalDays; row++) {
            for (int col = 0; col < 7 && day <= totalDays; col++) {
                final int currentDay = day; // necesario para usar dentro del lambda
                LocalDateTime fechaBoton = LocalDateTime.of(año, mes, currentDay, 0, 0);

                Button b = new Button(String.valueOf(currentDay));

                // Guardar botón en el mapa
                botonesPorFecha.put(fechaBoton, b);
                for (Registro registro : fechasOcupadas) {
                    if (estaEntreEnIcluido(registro, fechaBoton)){
                        b.setStyle("-fx-background-color: black;");
                    }
                }
                // Evento click
                Tooltip t = new Tooltip("Click izquierdo: entrada\nClick derecho: salida");
                b.setTooltip(t);
                b.setOnMouseClicked(v->mouseFunctionOnCalendar(v, año, mes, currentDay, totalDays,b,fechasOcupadas));
                b.setPrefWidth(100);
                b.setPrefHeight(100);

                calendarioGridPanel.add(b, col, row);
                day++;
            }
        }

    }
    boolean estaEntre(LocalDateTime fecha, LocalDateTime inicio, LocalDateTime fin) {
        return fecha.isAfter(inicio) && fecha.isBefore(fin);
    }

    boolean estaEntreEnIcluido(LocalDateTime fecha, LocalDateTime inicio, LocalDateTime fin) {

        if (estaEntre(fecha, inicio, fin))  return true;
        if(fecha.equals(fin)||fecha.equals(inicio)) return true;
        return false;
    }
    boolean estaEntreEnIcluido(Registro reg, LocalDateTime fecha) {
        LocalDateTime inicio = reg.getEnterTime();
        LocalDateTime fin = reg.getExitTime();
        if (estaEntre(fecha, inicio, fin))  return true;
        if(fecha.equals(fin)||fecha.equals(inicio)) return true;
        return false;
    }
    private void repintarCalendario(int año, int mes, int totalDays) {
        String informacionFechas = "";
            reservarButton.setOpacity(0.5);

        if(primeraFecha!=null){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d 'de' MMMM", new Locale("es", "ES"));
            String resultado = primeraFecha.format(formatter);
            informacionFechas+= "Desde " + resultado;
            diasSeleccionadosText.setVisible(true);
        } 
        if (segundaFecha!=null){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d 'de' MMMM", new Locale("es", "ES"));
            String resultado = segundaFecha.format(formatter);
            informacionFechas+= " - Hasta " + resultado;
            diasSeleccionadosText.setVisible(true);
        }
        if(primeraFecha!=null && segundaFecha!=null){
            reservarButton.setOpacity(1);
            informacionFechas += " ("+ChronoUnit.DAYS.between(primeraFecha, segundaFecha)+"dias ) ";
        }

        
        
        diasSeleccionadosText.setText(informacionFechas);

        for(int d = 1; d <= totalDays; d++) {
            LocalDateTime fechaActual = LocalDateTime.of(año, mes, d, 0, 0);
            Button bu = botonesPorFecha.get(fechaActual);
            if(bu == null) continue;

            // Fechas ocupadas
            boolean ocupada = fechasOcupadas.stream().anyMatch(reg -> estaEntreEnIcluido(reg, fechaActual));
            if(ocupada) {
                bu.setStyle("-fx-background-color: black;");
                continue;
            }

            // Fechas seleccionadas
            if(fechaActual.equals(primeraFecha) ) {
                bu.setStyle("-fx-background-color: red;");
                continue;
            }
            if(fechaActual.equals(segundaFecha)) {
                bu.setStyle("-fx-background-color: purple;");
                continue;
            }

            // Entre primera y segunda
            if(primeraFecha != null && segundaFecha != null && estaEntre(fechaActual, primeraFecha, segundaFecha)) {
                bu.setStyle("-fx-background-color: grey;");
            } else {
                bu.setStyle(""); // limpiar
            }
        }
}
    @FXML
    private void reservar(){
        boolean funciono = new RegistroService(JPAUtil.getEntityManager()).reservarFecha(new Registro.Builder()
        .cliente(Session.getInstance().getUsuarioActual())
        .habitacion(habitacionesVBox.getChildren()
            .stream()
            .filter(n->((RadioButton)n).isSelected())
            .map(n->(Habitacion)n.getUserData())
            .findFirst().orElse(null)
        )
        .enterTime(primeraFecha)
        .exitTime(segundaFecha)
        .build()
        );
        if(funciono)SceneManager.changeScene(Escena.REVISAR_RESERVA);
    }
}
