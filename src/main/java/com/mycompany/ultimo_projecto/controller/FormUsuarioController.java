package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.modelo.*;

import javafx.collections.FXCollections;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Formulario de alta y edicion de Usuario. El mismo controlador sirve para
 * los dos FXML: si se llama cargar(...) antes de mostrar, edita; si no, crea.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class FormUsuarioController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtUsuario;
    @FXML
    private TextField txtClave;
    @FXML
    private ComboBox<String> cmbRol;
    @FXML
    private Button btnGuardar;
    private Usuario original;
    private Usuario resultado;

    @FXML
    private void initialize() {
        List<String> roles = new ArrayList<>();
        for (Rol r : Rol.values()) {
            roles.add(r.name());
        }
        cmbRol.setItems(FXCollections.observableArrayList(roles));
        cmbRol.getSelectionModel().selectFirst();
    }

    public void cargar(Usuario valor) {
        original = valor;
        txtNombre.setText(valor.getNombre());
        txtUsuario.setText(valor.getUsuario());
        txtClave.setText(valor.getClave());
        cmbRol.setValue(valor.getRol().name());
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText().trim();
        if (nombre.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
            avisar("Nombre, usuario y clave son obligatorios.");
            return;
        }
        for (Usuario u : Datos.usuarios) {
            boolean mismo = original != null && u.getId() == original.getId();
            if (u.getUsuario().equals(usuario) && !mismo) {
                avisar("Ya existe un usuario con ese nombre de acceso.");
                return;
            }
        }

        int id;
        if (original == null) {
            id = 1;
            for (Usuario u : Datos.usuarios) {
                id = Math.max(id, u.getId() + 1);
            }
        } else {
            id = original.getId();
        }
        resultado = new Usuario(id, nombre, usuario, clave, Rol.valueOf(cmbRol.getValue()));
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

    public Usuario getResultado() {
        return resultado;
    }
}
