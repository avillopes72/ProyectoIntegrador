package com.comedor.vmce.controladorvista;

import com.comedor.vmce.VMCEmain;
import com.comedor.vmce.controladormodelo.ControlUsuarioM;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class RegistroControlV {

    @FXML private TextField txtNuevoUsuario;
    @FXML private TextField txtCedula;
    @FXML private PasswordField txtNuevaContrasena;
    @FXML private PasswordField txtConfirmarContrasena;
    @FXML private Label lblMensajeRegistro;

    private final ControlUsuarioM controlUsuarioM = new ControlUsuarioM();

    @FXML
    private void onRegistrarUsuario() {
        String nuevoUsuario = textoSeguro(txtNuevoUsuario);
        String cedula = textoSeguro(txtCedula);
        String nuevaContrasena = textoSeguro(txtNuevaContrasena);
        String confirmar = textoSeguro(txtConfirmarContrasena);

        String error = controlUsuarioM.registrarUsuario(nuevoUsuario, cedula, nuevaContrasena, confirmar);

        if (error != null) {
            mostrarError(error);
            return;
        }

        // Registro exitoso: regresamos al login para que inicie sesión.
        VMCEmain.cambiarVista("/com/comedor/vmce/vista/fxml/VistaUser.fxml", false);
    }

    @FXML
    private void onIrALogin() {
        VMCEmain.cambiarVista("/com/comedor/vmce/vista/fxml/VistaUser.fxml", false);
    }

    private String textoSeguro(TextField campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    private void mostrarError(String mensaje) {
        lblMensajeRegistro.setText(mensaje);
    }
}
