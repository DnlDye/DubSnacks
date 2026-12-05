package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.App;
import com.mycompany.ultimo_projecto.modelo.*;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;

/**
 * Panel principal: muestra el usuario activo y abre el módulo de su rol.
 */
public class DashboardController {

    @FXML
    private Label lbl_rol;

    @FXML
    private Label lbl_usuario;

    @FXML
    private Label lbl_bienvenida;

    @FXML
    private Button btn_exit;

    @FXML
    private Button btn_caja;

    @FXML
    private Button btn_cocina;

    @FXML
    private Button btn_admin;

    @FXML
    private void initialize() {
        Usuario usuario = App.getUsuario();
        if (usuario == null) {
            return;
        }

        lbl_usuario.setText(usuario.getNombre());
        lbl_rol.setText(usuario.getRol().name());
        lbl_bienvenida.setText("Bienvenido, " + usuario.getNombre());

        btn_caja.setDisable(!puede(Rol.CAJERO));
        btn_cocina.setDisable(!puede(Rol.COCINERO));
        btn_admin.setDisable(!puede(Rol.ADMINISTRADOR));

    }

    private boolean puede(Rol requerido) {
        Rol rol = App.getUsuario().getRol();
        boolean esDeModulo = rol == Rol.CAJERO || rol == Rol.COCINERO || rol == Rol.ADMINISTRADOR;
        if (!esDeModulo) {
            return true;
        }
        return rol == requerido;
    }

    @FXML
    private void abrirCaja() {
        navegar("caja");
    }

    @FXML
    private void abrirCocina() {
        navegar("cocina");
    }

    @FXML
    private void abrirAdmin() {
        navegar("admin");
    }

    @FXML
    private void cerrarSesion() {
        App.cerrarSesion();
        navegar("login");
    }

    private void navegar(String fxml) {
        try {
            App.setRoot(fxml);
        } catch (IOException ex) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("DubSnacks");
            alerta.setHeaderText("No se pudo abrir la pantalla");
            alerta.setContentText(ex.getMessage());
            alerta.showAndWait();
        }
    }
}
