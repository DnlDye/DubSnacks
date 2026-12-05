package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.App;
import com.mycompany.ultimo_projecto.modelo.*;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

/**
 * Controlador de la pantalla de acceso del personal.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtClave;

    @FXML
    private Label lblError;

    @FXML
    private void entrar() {
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText();

        if (usuario.isEmpty() || clave.isEmpty()) {
            lblError.setText("Escribe usuario y contraseña.");
            return;
        }

        for (Usuario u : Datos.usuarios) {
            if (u.getUsuario().equals(usuario) && u.iniciarSesion(usuario, clave)) {
                try {
                    App.iniciarSesion(u);
                    App.setRoot("dashboard");
                } catch (IOException ex) {
                    lblError.setText("No se pudo abrir el panel: " + ex.getMessage());
                }
                return;
            }
        }

        lblError.setText("Usuario o contraseña incorrectos.");
        txtClave.clear();
    }
}
