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
 * Formulario de alta y edicion de Categoria. El mismo controlador sirve para
 * los dos FXML: si se llama cargar(...) antes de mostrar, edita; si no, crea.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class FormCategoriaController {

    @FXML
    private TextField txtNombre;
    @FXML
    private ComboBox<String> cmbActiva;
    @FXML
    private Button btnGuardar;
    private Categoria original;
    private Categoria resultado;

    @FXML
    private void initialize() {
        cmbActiva.setItems(FXCollections.observableArrayList("Si", "No"));
        cmbActiva.getSelectionModel().selectFirst();
    }

    public void cargar(Categoria valor) {
        original = valor;
        txtNombre.setText(valor.getNombre());
        cmbActiva.setValue(valor.isActiva() ? "Si" : "No");
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            avisar("El nombre es obligatorio.");
            return;
        }

        int id;
        if (original == null) {
            id = 1;
            for (Categoria c : Datos.categorias) {
                id = Math.max(id, c.getId() + 1);
            }
        } else {
            id = original.getId();
        }
        resultado = new Categoria(id, nombre, "Si".equals(cmbActiva.getValue()));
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

    public Categoria getResultado() {
        return resultado;
    }
}
