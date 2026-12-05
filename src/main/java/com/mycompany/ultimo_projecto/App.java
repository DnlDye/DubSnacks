package com.mycompany.ultimo_projecto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.mycompany.ultimo_projecto.modelo.Datos;
import com.mycompany.ultimo_projecto.modelo.Usuario;

import java.io.IOException;

/**
 * JavaFX App — punto de entrada del sistema DubSnacks.
 */
public class App extends Application {

    private static Scene scene;
    private static Usuario usuarioActual;

    @Override
    public void start(Stage stage) throws IOException {
        Datos.inicializar();   //txt
        scene = new Scene(loadFXML("login"), 1000, 680);
        stage.setTitle("Demo Build 1.0.0");
        stage.setScene(scene);
        stage.show();
    }

    public static void iniciarSesion(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static void cerrarSesion() {
        usuarioActual = null;
    }

    public static Usuario getUsuario() {
        return usuarioActual;
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}
