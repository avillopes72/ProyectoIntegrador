package com.comedor.vmce.controladorvista;

import com.comedor.vmce.controladormodelo.ControlPlatoM;
import com.comedor.vmce.modelo.clases.Plato;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class PlatoControlV {

    @FXML private Label lblTituloFormulario;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextArea txtDescripcion;
    @FXML private TextField txtPrecio;
    @FXML private Label lblMensajePlato;

    private final ControlPlatoM controlPlatoM = new ControlPlatoM();

    // Si es null, estamos creando un plato nuevo. Si no, editando este.
    private Plato platoEnEdicion;

    /**
     * Configura el formulario según si se va a crear o editar un plato.
     * Debe llamarse justo después de cargar el FXML, antes de mostrar la ventana.
     */
    public void configurar(Plato platoExistente) {
        this.platoEnEdicion = platoExistente;

        if (platoExistente != null) {
            lblTituloFormulario.setText("Editar Plato");
            txtCodigo.setText(platoExistente.getCodigo());
            txtNombre.setText(platoExistente.getNombre());
            txtDescripcion.setText(platoExistente.getDescripcion());
            txtPrecio.setText(String.valueOf(platoExistente.getPrecio()));
        } else {
            lblTituloFormulario.setText("Nuevo Plato");
        }
    }

    @FXML
    private void onGuardarPlato() {
        String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim();
        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText() == null ? "" : txtDescripcion.getText().trim();
        String precioTexto = txtPrecio.getText() == null ? "" : txtPrecio.getText().trim();

        String error;
        if (platoEnEdicion == null) {
            error = controlPlatoM.crearPlato(codigo, nombre, descripcion, precioTexto);
        } else {
            error = controlPlatoM.editarPlato(platoEnEdicion.getCodigo(), codigo, nombre, descripcion, precioTexto);
        }

        if (error != null) {
            lblMensajePlato.setText(error);
            return;
        }

        cerrarVentana();
    }

    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }
}
