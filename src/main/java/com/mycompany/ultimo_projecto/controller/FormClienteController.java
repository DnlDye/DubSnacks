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
 * Formulario de alta y edicion de Cliente. El mismo controlador sirve para
 * los dos FXML: si se llama cargar(...) antes de mostrar, edita; si no, crea.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class FormClienteController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtDireccion;
    @FXML
    private Button btnGuardar;
    private Cliente original;
    private Cliente resultado;

    @FXML
    private void initialize() {
        // sin combos
    }

    public void cargar(Cliente valor) {
        original = valor;
        txtNombre.setText(valor.getNombre());
        txtTelefono.setText(valor.getTelefono());
        txtDireccion.setText(valor.getDireccion());
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String direccion = txtDireccion.getText().trim();
        if (nombre.isEmpty() || telefono.isEmpty() || direccion.isEmpty()) {
            avisar("Nombre, telefono y direccion son obligatorios.");
            return;
        }

        int id;
        if (original == null) {
            id = 1;
            for (Cliente c : Datos.clientes) {
                id = Math.max(id, c.getId() + 1);
            }
        } else {
            id = original.getId();
        }
        resultado = new Cliente(id, nombre, telefono, direccion);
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

    public Cliente getResultado() {
        return resultado;
    }
}
