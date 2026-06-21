package com.comedor.vmce.controladorvista;

import com.comedor.vmce.VMCEmain;
import com.comedor.vmce.controladormodelo.ControlMenuM;
import com.comedor.vmce.controladormodelo.ControlPlatoM;
import com.comedor.vmce.modelo.clases.Plato;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;


public class HomeControlV {

    @FXML private Label lblUsuarioConectado;
    @FXML private Label lblMensajeHome;

    @FXML private TableView<Plato> tablaPlatos;
    @FXML private TableColumn<Plato, String> colCodigo;
    @FXML private TableColumn<Plato, String> colNombre;
    @FXML private TableColumn<Plato, String> colDescripcion;
    @FXML private TableColumn<Plato, Double> colPrecio;

    @FXML private TableView<Plato> tablaMenu;
    @FXML private TableColumn<Plato, String> colCodigoMenu;
    @FXML private TableColumn<Plato, String> colNombreMenu;
    @FXML private TableColumn<Plato, Double> colPrecioMenu;

    private final ControlPlatoM controlPlatoM = new ControlPlatoM();
    private final ControlMenuM controlMenuM = new ControlMenuM();

    @FXML
    public void initialize() {
        if (SesionActual.getUsuarioActivo() != null) {
            lblUsuarioConectado.setText("Conectado: " + SesionActual.getUsuarioActivo());
        }

        configurarColumnas();
        tablaPlatos.setItems(controlPlatoM.obtenerTodos());
        tablaMenu.setItems(controlMenuM.obtenerPlatosEnMenu());
    }

    private void configurarColumnas() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        colCodigoMenu.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombreMenu.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecioMenu.setCellValueFactory(new PropertyValueFactory<>("precio"));
    }

    // ---------------------------------------------------------------
    // platos (vía PlatoControlV / formulario modal)
    // ---------------------------------------------------------------

    @FXML
    private void onNuevoPlato() {
        abrirFormularioPlato(null);
    }

    @FXML
    private void onEditarPlato() {
        Plato seleccionado = tablaPlatos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un plato de la tabla para editar.");
            return;
        }
        abrirFormularioPlato(seleccionado);
    }

    @FXML
    private void onEliminarPlato() {
        Plato seleccionado = tablaPlatos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un plato de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Desea eliminar el plato \"" + seleccionado.getNombre() + "\"?");

        confirmacion.showAndWait().ifPresent(respuesta -> {
            if (respuesta.getButtonData().isDefaultButton()) {
                controlPlatoM.eliminarPlato(seleccionado);
                mostrarMensaje("Plato eliminado correctamente.");
            }
        });
    }

    private void abrirFormularioPlato(Plato platoExistente) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/comedor/vmce/vista/fxml/VistaPlato.fxml"));
            Parent root = loader.load();

            PlatoControlV controlador = loader.getController();
            controlador.configurar(platoExistente);

            Stage stageModal = new Stage();
            stageModal.setTitle(platoExistente == null ? "Nuevo Plato" : "Editar Plato");
            stageModal.initModality(Modality.APPLICATION_MODAL);
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/com/comedor/vmce/vista/css/estilos.css").toExternalForm());
            stageModal.setScene(scene);
            stageModal.setResizable(false);
            stageModal.showAndWait();

            mostrarMensaje("");
        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Ocurrió un error al abrir el formulario de plato.");
        }
    }

    // ---------------------------------------------------------------
    // Gestión del menú público (vía ControlMenuM)
    // ---------------------------------------------------------------

    @FXML
    private void onAgregarAlMenu() {
        Plato seleccionado = tablaPlatos.getSelectionModel().getSelectedItem();
        String error = controlMenuM.agregarAlMenu(seleccionado);
        mostrarMensaje(error != null ? error : "Plato agregado al menú público.");
    }

    @FXML
    private void onQuitarDelMenu() {
        Plato seleccionado = tablaMenu.getSelectionModel().getSelectedItem();
        String error = controlMenuM.quitarDelMenu(seleccionado);
        mostrarMensaje(error != null ? error : "Plato quitado del menú público.");
    }

    // ---------------------------------------------------------------
    // Navegación
    // ---------------------------------------------------------------

    @FXML
    private void onAbrirVistaMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/comedor/vmce/vista/fxml/VistaMenu.fxml"));
            Parent root = loader.load();

            Stage stageMenu = new Stage();
            stageMenu.setTitle("Menú del Comedor - Pantalla pública");
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/com/comedor/vmce/vista/css/estilos.css").toExternalForm());
            stageMenu.setScene(scene);
            stageMenu.setFullScreen(true);
            stageMenu.setFullScreenExitHint("Presione ESC para salir de la pantalla completa");
            stageMenu.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Ocurrió un error al abrir la vista del menú.");
        }
    }

    @FXML
    private void onCerrarSesion() {
        SesionActual.cerrarSesion();
        VMCEmain.cambiarVista("/com/comedor/vmce/vista/fxml/VistaUser.fxml", false);
    }

    private void mostrarMensaje(String mensaje) {
        lblMensajeHome.setText(mensaje);
    }
}
