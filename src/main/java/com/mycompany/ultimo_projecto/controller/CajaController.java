package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.App;
import com.mycompany.ultimo_projecto.modelo.*;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador de caja: pedidos pendientes, facturación y envío a cocina.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class CajaController {

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    private ChoiceBox<String> cmbFiltro;

    @FXML
    private TableView<Pedido> tblPedidos;

    @FXML
    private TableColumn<Pedido, String> colNum;

    @FXML
    private TableColumn<Pedido, String> colTipo;

    @FXML
    private TableColumn<Pedido, String> colCliente;

    @FXML
    private TableColumn<Pedido, String> colHora;

    @FXML
    private Label lblPedido;

    @FXML
    private TableView<DetallePedido> tblDetalle;

    @FXML
    private TableColumn<DetallePedido, String> colCant;

    @FXML
    private TableColumn<DetallePedido, String> colProducto;

    @FXML
    private TableColumn<DetallePedido, String> colSubtotal;

    @FXML
    private Label lblSubtotal;

    @FXML
    private Label lblImpuesto;

    @FXML
    private Label lblTotal;

    @FXML
    private ComboBox<String> cmbMetodoPago;

    @FXML
    private void initialize() {
        colNum.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().getId())));
        colTipo.setCellValueFactory(c -> new ReadOnlyStringWrapper(tipo(c.getValue())));
        colCliente.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCliente().getNombre()));
        colHora.setCellValueFactory(c -> new ReadOnlyStringWrapper(HORA.format(c.getValue().getFecha())));

        colCant.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().getCantidad())));
        colProducto.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getProducto().getNombre()));
        colSubtotal.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%.2f", c.getValue().subtotal())));

        cmbMetodoPago.setItems(FXCollections.observableArrayList("Efectivo", "Tarjeta", "Transferencia"));

        cmbFiltro.getSelectionModel().selectedItemProperty().addListener((o, a, b) -> recargar());
        tblPedidos.getSelectionModel().selectedItemProperty().addListener((o, a, b) -> mostrarDetalle(b));

        cmbFiltro.getSelectionModel().selectFirst();
        recargar();
        mostrarDetalle(null);
    }

    @FXML
    private void recargar() {
        String filtro = cmbFiltro.getValue();
        List<Pedido> lista = new ArrayList<>();
        for (Pedido p : Datos.pendientes()) {
            if (filtro == null || filtro.startsWith("Todos") || filtro.equals(baseTipo(p))) {
                lista.add(p);
            }
        }
        tblPedidos.setItems(FXCollections.observableArrayList(lista));
    }

    @FXML
    private void nuevoPedido() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("nuevo_pedido.fxml"));
            Parent raiz = loader.load();
            NuevoPedidoController control = loader.getController();

            Stage dialogo = new Stage();
            dialogo.initModality(Modality.APPLICATION_MODAL);
            dialogo.initOwner(tblPedidos.getScene().getWindow());
            dialogo.setTitle("DubSnacks - Nuevo pedido");
            dialogo.setScene(new Scene(raiz));
            dialogo.showAndWait();

            Pedido creado = control.getResultado();
            if (creado == null) {
                return;
            }
            if (creado instanceof PedidoMesa) {
                ((PedidoMesa) creado).getMesa().ocupar();
            }
            Datos.pedidos.add(creado);
            guardar();
            recargar();
            tblPedidos.getSelectionModel().select(creado);
            mostrarDetalle(creado);
        } catch (IOException ex) {
            avisar("No se pudo abrir el formulario: " + ex.getMessage());
        }
    }

    @FXML
    private void facturar() {
        Pedido pedido = tblPedidos.getSelectionModel().getSelectedItem();
        if (pedido == null) {
            avisar("Selecciona un pedido pendiente.");
            return;
        }
        if (cmbMetodoPago.getValue() == null) {
            avisar("Selecciona el método de pago.");
            return;
        }

        MetodoPago metodo = MetodoPago.valueOf(cmbMetodoPago.getValue().toUpperCase());

        pedido.setEstado(EstadoPedido.FACTURADO);
        Factura factura = new Factura(Datos.nuevaFactura(), LocalDateTime.now(), metodo,
                pedido.subtotal(), pedido.impuesto(), pedido.total(), pedido);
        Datos.facturas.add(factura);

        OrdenCocina orden = new OrdenCocina(Datos.nuevaOrden(), pedido, LocalDateTime.now());
        Datos.ordenes.add(orden);

        guardar();

        recargar();
        mostrarDetalle(null);
        avisar("Factura #" + factura.getNumero() + " emitida · orden enviada a cocina.");
    }

    @FXML
    private void cancelar() {
        Pedido pedido = tblPedidos.getSelectionModel().getSelectedItem();
        if (pedido == null) {
            avisar("Selecciona un pedido pendiente.");
            return;
        }
        pedido.setEstado(EstadoPedido.CANCELADO);
        if (pedido instanceof PedidoMesa) {
            ((PedidoMesa) pedido).getMesa().liberar();
        }
        Datos.pedidos.remove(pedido);
        guardar();
        recargar();
        mostrarDetalle(null);
    }

    @FXML
    private void volverDashboard() {
        try {
            App.setRoot("dashboard");
        } catch (IOException ex) {
            avisar(ex.getMessage());
        }
    }

    private void mostrarDetalle(Pedido pedido) {
        if (pedido == null) {
            tblDetalle.setItems(FXCollections.observableArrayList());
            lblPedido.setText("Pedido #---");
            lblSubtotal.setText("Subtotal   L. 0.00");
            lblImpuesto.setText("Impuesto   L. 0.00");
            lblTotal.setText("Total   L. 0.00");
            return;
        }
        tblDetalle.setItems(FXCollections.observableArrayList(pedido.getDetalles()));
        lblPedido.setText("Pedido #" + pedido.getId() + " · " + tipo(pedido));
        lblSubtotal.setText(String.format("Subtotal   L. %.2f", pedido.subtotal()));
        lblImpuesto.setText(String.format("Impuesto   L. %.2f", pedido.impuesto()));
        lblTotal.setText(String.format("Total   L. %.2f", pedido.total()));
    }

    private String baseTipo(Pedido pedido) {
        if (pedido instanceof PedidoMesa) {
            return "Mesa";
        }
        if (pedido instanceof PedidoVentanilla) {
            return "Ventanilla";
        }
        return "Domicilio";
    }

    private String tipo(Pedido pedido) {
        if (pedido instanceof PedidoMesa) {
            return "Mesa " + ((PedidoMesa) pedido).getMesa().getNumero();
        }
        if (pedido instanceof PedidoVentanilla) {
            return "Ventanilla";
        }
        return "Domicilio";
    }

    private void guardar() {
        try {
            Datos.guardarPedidos();
            Datos.guardarFacturas();
            Datos.guardarOrdenes();
            Datos.guardarMesas();
        } catch (IOException ex) {
            avisar("No se pudo guardar: " + ex.getMessage());
        }
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Caja");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
