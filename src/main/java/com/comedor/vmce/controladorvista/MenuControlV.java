package com.comedor.vmce.controladorvista;

import com.comedor.vmce.controladormodelo.ControlMenuM;
import com.comedor.vmce.modelo.clases.Plato;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class MenuControlV {

    @FXML private FlowPane contenedorPlatos;
    @FXML private Label lblFecha;

    private final ControlMenuM controlMenuM = new ControlMenuM();

    @FXML
    public void initialize() {
        mostrarFechaActual();
        renderizarPlatos();

        controlMenuM.obtenerPlatosEnMenu()
                .addListener((ListChangeListener<Plato>) cambio -> renderizarPlatos());
    }

    private void mostrarFechaActual() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        String fecha = LocalDate.now().format(formato);
        lblFecha.setText(capitalizar(fecha));
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }

    private void renderizarPlatos() {
        contenedorPlatos.getChildren().clear();

        if (controlMenuM.obtenerPlatosEnMenu().isEmpty()) {
            Label vacio = new Label("No hay platos disponibles en el menú por el momento.");
            vacio.getStyleClass().add("mensaje-menu-vacio");
            contenedorPlatos.getChildren().add(vacio);
            return;
        }

        for (Plato plato : controlMenuM.obtenerPlatosEnMenu()) {
            contenedorPlatos.getChildren().add(crearTarjetaPlato(plato));
        }
    }

    private VBox crearTarjetaPlato(Plato plato) {
        VBox tarjeta = new VBox(8);
        tarjeta.getStyleClass().add("tarjeta-plato");
        tarjeta.setPrefWidth(300);
        tarjeta.setPrefHeight(220);

        Label nombre = new Label(plato.getNombre());
        nombre.getStyleClass().add("nombre-plato");
        nombre.setWrapText(true);

        Label descripcion = new Label(plato.getDescripcion());
        descripcion.getStyleClass().add("descripcion-plato");
        descripcion.setWrapText(true);

        Label precio = new Label(String.format("$ %.2f", plato.getPrecio()));
        precio.getStyleClass().add("precio-plato");

        Label codigo = new Label("Código: " + plato.getCodigo());
        codigo.getStyleClass().add("codigo-plato");

        tarjeta.getChildren().addAll(nombre, descripcion, precio, codigo);
        return tarjeta;
    }
}
