package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.modelo.*;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

/**
 * Formulario de alta y edicion de Producto. El mismo controlador sirve para
 * los dos FXML: si se llama cargar(...) antes de mostrar, edita; si no, crea.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class FormProductoController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtDescripcion;
    @FXML
    private TextField txtPrecio;
    @FXML
    private ComboBox<String> cmbDisponible;
    @FXML
    private ComboBox<String> cmbCategoria;
    @FXML
    private Button btnGuardar;
    private Producto original;
    private Producto resultado;

    @FXML
    private void initialize() {
        cmbDisponible.setItems(FXCollections.observableArrayList("Si", "No"));
        cmbDisponible.getSelectionModel().selectFirst();

        List<String> nombres = new ArrayList<>();
        for (Categoria c : Datos.categorias) {
            if (c.isActiva()) {
                nombres.add(c.getNombre());
            }
        }
        cmbCategoria.setItems(FXCollections.observableArrayList(nombres));
        if (!nombres.isEmpty()) {
            cmbCategoria.getSelectionModel().selectFirst();
        }
    }

    public void cargar(Producto valor) {
        original = valor;
        txtNombre.setText(valor.getNombre());
        txtDescripcion.setText(valor.getDescripcion());
        txtPrecio.setText(String.valueOf(valor.getPrecio()));
        cmbDisponible.setValue(valor.isDisponible() ? "Si" : "No");
        cmbCategoria.setValue(valor.getCategoria() == null ? null : valor.getCategoria().getNombre());
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        if (nombre.isEmpty()) {
            avisar("El nombre es obligatorio.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException ex) {
            avisar("El precio debe ser un numero.");
            return;
        }
        if (precio <= 0) {
            avisar("El precio debe ser mayor que cero.");
            return;
        }

        Categoria categoria = null;
        for (Categoria c : Datos.categorias) {
            if (c.getNombre().equals(cmbCategoria.getValue())) {
                categoria = c;
            }
        }
        if (categoria == null) {
            avisar("Selecciona una categoria activa.");
            return;
        }

        int id;
        if (original == null) {
            id = 1;
            for (Producto p : Datos.productos) {
                id = Math.max(id, p.getId() + 1);
            }
        } else {
            id = original.getId();
        }
        resultado = new Producto(id, nombre, descripcion, precio,
                "Si".equals(cmbDisponible.getValue()), categoria);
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

    public Producto getResultado() {
        return resultado;
    }
}
