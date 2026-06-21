package com.comedor.vmce;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class VMCEmain extends Application {

    private static Stage stagePrincipal;

    @Override
    public void start(Stage primaryStage) {
        stagePrincipal = primaryStage;
        primaryStage.setTitle("Sistema de Comedor - Acceso del Personal");
        cambiarVista("/com/comedor/vmce/vista/fxml/VistaUser.fxml", false);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /*Cambia la escena de la ventana principal (login/registro <-> home)   */
    public static void cambiarVista(String rutaFxml, boolean maximizado) {
        try {
            URL url = VMCEmain.class.getResource(rutaFxml);
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(VMCEmain.class.getResource("/com/comedor/vmce/vista/css/estilos.css").toExternalForm());
            stagePrincipal.setScene(scene);
            stagePrincipal.setMaximized(maximizado);
            stagePrincipal.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Stage getStagePrincipal() {
        return stagePrincipal;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
