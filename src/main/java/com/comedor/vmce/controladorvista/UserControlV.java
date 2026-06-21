package com.comedor.vmce.controladorvista;

import com.comedor.vmce.VMCEmain;
import com.comedor.vmce.controladormodelo.ControlUsuarioM;
import com.comedor.vmce.modelo.clases.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Optional;

public class UserControlV {

    @FXML private TextField txtUsuarioLogin;
    @FXML private PasswordField txtContrasenaLogin;
    @FXML private Label lblMensajeLogin;

    private final ControlUsuarioM controlUsuarioM = new ControlUsuarioM();

    @FXML
    private void onIniciarSesion() {
        String usuario = textoSeguro(txtUsuarioLogin);
        String contrasena = textoSeguro(txtContrasenaLogin);

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarError("Debe completar usuario y contraseña.");
            return;
        }

        Optional<Usuario> usuarioValidado = controlUsuarioM.iniciarSesion(usuario, contrasena);

        if (usuarioValidado.isPresent()) {
            SesionActual.setUsuarioActivo(usuarioValidado.get());
            VMCEmain.cambiarVista("/com/comedor/vmce/vista/fxml/VistaHome.fxml", true);
        } else if (!controlUsuarioM.existeUsuario(usuario)) {
            mostrarError("No existe un usuario con ese nombre.");
        } else {
            mostrarError("Contraseña incorrecta.");
        }
    }

    @FXML
    private void onIrARegistro() {
        VMCEmain.cambiarVista("/com/comedor/vmce/vista/fxml/VistaRegistro.fxml", false);
    }

    private String textoSeguro(TextField campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    private void mostrarError(String mensaje) {
        lblMensajeLogin.getStyleClass().removeAll("mensaje-exito");
        if (!lblMensajeLogin.getStyleClass().contains("mensaje-error")) {
            lblMensajeLogin.getStyleClass().add("mensaje-error");
        }
        lblMensajeLogin.setText(mensaje);
    }
}
