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
 * Formulario de alta y edicion de Mesa. El mismo controlador sirve para
 * los dos FXML: si se llama cargar(...) antes de mostrar, edita; si no, crea.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class FormMesaController {

    @FXML
    private TextField txtNumero;
    @FXML
    private TextField txtCapacidad;
    @FXML
    private ComboBox<String> cmbEstado;
    @FXML
    private Button btnGuardar;
    private Mesa original;
    private Mesa resultado;

    @FXML
    private void initialize() {
        cmbEstado.setItems(FXCollections.observableArrayList("LIBRE", "OCUPADA", "RESERVADA"));
        cmbEstado.getSelectionModel().selectFirst();
    }

    public void cargar(Mesa valor) {
        original = valor;
        txtNumero.setText(String.valueOf(valor.getNumero()));
        txtCapacidad.setText(String.valueOf(valor.getCapacidad()));
        cmbEstado.setValue(valor.getEstado().name());
    }

    @FXML
    private void guardar() {
        int numero;
        int capacidad;
        try {
            numero = Integer.parseInt(txtNumero.getText().trim());
            capacidad = Integer.parseInt(txtCapacidad.getText().trim());
        } catch (NumberFormatException ex) {
            avisar("Numero y capacidad deben ser numeros enteros.");
            return;
        }
        if (numero <= 0 || capacidad <= 0) {
            avisar("Numero y capacidad deben ser mayores que cero.");
            return;
        }
        for (Mesa m : Datos.mesas) {
            boolean misma = original != null && m.getNumero() == original.getNumero();
            if (m.getNumero() == numero && !misma) {
                avisar("Ya existe una mesa con ese numero.");
                return;
            }
        }
        resultado = new Mesa(numero, capacidad, EstadoMesa.valueOf(cmbEstado.getValue()));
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

    public Mesa getResultado() {
        return resultado;
    }
}
