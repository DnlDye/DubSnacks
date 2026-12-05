package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.App;
import com.mycompany.ultimo_projecto.modelo.*;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador de cocina: cola de órdenes facturadas y cambio de estado.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class CocinaController {

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    private TableView<OrdenCocina> tblOrdenes;

    @FXML
    private TableColumn<OrdenCocina, String> colOrden;

    @FXML
    private TableColumn<OrdenCocina, String> colIngreso;

    @FXML
    private TableColumn<OrdenCocina, String> colTipo;

    @FXML
    private TableColumn<OrdenCocina, String> colEstado;

    @FXML
    private Label lblOrden;

    @FXML
    private Label lblMesa;

    @FXML
    private ListView<String> lstDetalle;

    @FXML
    private Label lblInicio;

    @FXML
    private Label lblFin;

    @FXML
    private Label lblEstado;

    @FXML
    private void initialize() {
        colOrden.setCellValueFactory(c -> new ReadOnlyStringWrapper("#" + c.getValue().getNumero()));
        colIngreso.setCellValueFactory(c -> new ReadOnlyStringWrapper(HORA.format(c.getValue().getHoraIngreso())));
        colTipo.setCellValueFactory(c -> new ReadOnlyStringWrapper(tipo(c.getValue().getPedido())));
        colEstado.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getEstado().name()));

        tblOrdenes.getSelectionModel().selectedItemProperty().addListener((o, a, b) -> mostrar(b));
        recargar();
        mostrar(null);
    }

    @FXML
    private void recargar() {
        List<OrdenCocina> lista = new ArrayList<>(Datos.ordenes);
        lista.sort((a, b) -> a.getHoraIngreso().compareTo(b.getHoraIngreso()));
        tblOrdenes.setItems(FXCollections.observableArrayList(lista));
    }

    @FXML
    private void iniciar() {
        OrdenCocina orden = tblOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) {
            avisar("Selecciona una orden.");
            return;
        }
        orden.iniciar();
        guardar();
        recargar();
        mostrar(orden);
    }

    @FXML
    private void listo() {
        OrdenCocina orden = tblOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) {
            avisar("Selecciona una orden.");
            return;
        }
        orden.terminar();
        guardar();
        recargar();
        mostrar(orden);
    }

    @FXML
    private void volverDashboard() {
        try {
            App.setRoot("dashboard");
        } catch (IOException ex) {
            avisar(ex.getMessage());
        }
    }

    private void mostrar(OrdenCocina orden) {
        if (orden == null) {
            lblOrden.setText("Orden #---");
            lblMesa.setText("—");
            lstDetalle.setItems(FXCollections.observableArrayList());
            lblInicio.setText("Inicio:  --:--");
            lblFin.setText("Fin:  --:--");
            lblEstado.setText("Estado: —");
            return;
        }

        Pedido pedido = orden.getPedido();
        lblOrden.setText("Orden #" + orden.getNumero());
        lblMesa.setText(tipo(pedido) + " · pedido #" + pedido.getId());

        List<String> lineas = new ArrayList<>();
        for (DetallePedido d : pedido.getDetalles()) {
            lineas.add(d.getCantidad() + "x " + d.getProducto().getNombre());
        }
        lstDetalle.setItems(FXCollections.observableArrayList(lineas));

        lblInicio.setText("Inicio:  " + (orden.getHoraInicio() == null ? "--:--" : HORA.format(orden.getHoraInicio())));
        lblFin.setText("Fin:  " + (orden.getHoraFin() == null ? "--:--" : HORA.format(orden.getHoraFin())));
        lblEstado.setText("Estado: " + orden.getEstado().name());
    }

    private String tipo(Pedido pedido) {
        // casting
        if (pedido instanceof PedidoMesa) {
            return "Mesa " + ((PedidoMesa) pedido).getMesa().getNumero();
        }
        if (pedido instanceof PedidoVentanilla) {
            return "Ventanilla";
        }
        return "Domicilio";
    }

    @FXML
    private void eliminar() {
        OrdenCocina orden = tblOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) {
            avisar("Selecciona una orden de la tabla.");
            return;
        }
        if (orden.getEstado() != EstadoPedido.LISTO) {
            avisar("Solo se pueden eliminar ordenes en estado LISTO.");
            return;
        }
        Datos.ordenes.removeIf(o -> o.getNumero() == orden.getNumero());
        guardar();
        recargar();
    }

    private void guardar() {
        try {
            Datos.guardarOrdenes();
            Datos.guardarPedidos();
        } catch (IOException ex) {
            avisar("No se pudo guardar: " + ex.getMessage());
        }
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Cocina");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
