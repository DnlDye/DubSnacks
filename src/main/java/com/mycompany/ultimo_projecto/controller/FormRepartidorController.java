package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.modelo.*;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Formulario de alta y edicion de Repartidor. El mismo controlador sirve para
 * los dos FXML: si se llama cargar(...) antes de mostrar, edita; si no, crea.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class FormRepartidorController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Button btnGuardar;
    private Repartidor original;
    private Repartidor resultado;

    @FXML
    private void initialize() {
        // sin combos
    }

    public void cargar(Repartidor valor) {
        original = valor;
        txtNombre.setText(valor.getNombre());
        txtTelefono.setText(valor.getTelefono());
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (nombre.isEmpty() || telefono.isEmpty()) {
            avisar("Nombre y telefono son obligatorios.");
            return;
        }
        resultado = new Repartidor(nombre, telefono);
    }

    @FXML
    private void cancelar() {
        resultado = null;
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) btnGuardar.getScene().getWindow();
        stage.close();
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("DubSnacks");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public Repartidor getResultado() {
        return resultado;
    }
}
