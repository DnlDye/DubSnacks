package com.mycompany.ultimo_projecto.controller;

import com.mycompany.ultimo_projecto.modelo.CantidadInvalidaException;
import com.mycompany.ultimo_projecto.modelo.Cliente;
import com.mycompany.ultimo_projecto.modelo.Datos;
import com.mycompany.ultimo_projecto.modelo.DetallePedido;
import com.mycompany.ultimo_projecto.modelo.EstadoMesa;
import com.mycompany.ultimo_projecto.modelo.Mesa;
import com.mycompany.ultimo_projecto.modelo.Pedido;
import com.mycompany.ultimo_projecto.modelo.PedidoDomicilio;
import com.mycompany.ultimo_projecto.modelo.PedidoMesa;
import com.mycompany.ultimo_projecto.modelo.PedidoVentanilla;
import com.mycompany.ultimo_projecto.modelo.Producto;
import com.mycompany.ultimo_projecto.modelo.Repartidor;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Formulario modal para armar un pedido nuevo desde caja.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class NuevoPedidoController {

    private static final double IMPUESTO = 0.15;

    @FXML
    private ComboBox<String> cmbTipo;

    @FXML
    private ComboBox<Cliente> cmbCliente;

    @FXML
    private VBox pnlMesa;

    @FXML
    private ComboBox<Mesa> cmbMesa;

    @FXML
    private VBox pnlVentanilla;

    @FXML
    private TextField txtNombreRecoge;

    @FXML
    private TextField txtTurno;

    @FXML
    private VBox pnlDomicilio;

    @FXML
    private TextField txtDireccion;

    @FXML
    private TextField txtTelefono;

    @FXML
    private ComboBox<Repartidor> cmbRepartidor;

    @FXML
    private TextField txtCostoEnvio;

    @FXML
    private ComboBox<Producto> cmbProducto;

    @FXML
    private Spinner<Integer> spnCantidad;

    @FXML
    private TableView<DetallePedido> tblDetalles;

    @FXML
    private TableColumn<DetallePedido, String> colCant;

    @FXML
    private TableColumn<DetallePedido, String> colProducto;

    @FXML
    private TableColumn<DetallePedido, String> colSubtotal;

    @FXML
    private Label lblSubtotal;

    @FXML
    private Label lblTotal;

    private final List<DetallePedido> detalles = new ArrayList<>();
    private Pedido resultado;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Mesa", "Ventanilla", "Domicilio"));

        cmbCliente.setItems(FXCollections.observableArrayList(Datos.clientes));
        cmbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente c) {
                return c == null ? "" : c.getNombre();
            }

            @Override
            public Cliente fromString(String s) {
                return null;
            }
        });

        List<Mesa> libres = new ArrayList<>();
        for (Mesa m : Datos.mesas) {
            if (m.getEstado() == EstadoMesa.LIBRE) {
                libres.add(m);
            }
        }
        cmbMesa.setItems(FXCollections.observableArrayList(libres));
        cmbMesa.setConverter(new StringConverter<Mesa>() {
            @Override
            public String toString(Mesa m) {
                return m == null ? "" : "Mesa " + m.getNumero() + "  (" + m.getCapacidad() + " pax)";
            }

            @Override
            public Mesa fromString(String s) {
                return null;
            }
        });

        cmbRepartidor.setItems(FXCollections.observableArrayList(Datos.repartidores));
        cmbRepartidor.setConverter(new StringConverter<Repartidor>() {
            @Override
            public String toString(Repartidor r) {
                return r == null ? "" : r.getNombre();
            }

            @Override
            public Repartidor fromString(String s) {
                return null;
            }
        });

        List<Producto> disponibles = new ArrayList<>();
        for (Producto p : Datos.productos) {
            if (p.isDisponible()) {
                disponibles.add(p);
            }
        }
        cmbProducto.setItems(FXCollections.observableArrayList(disponibles));
        cmbProducto.setConverter(new StringConverter<Producto>() {
            @Override
            public String toString(Producto p) {
                return p == null ? "" : p.getNombre() + "  L. " + String.format("%.2f", p.calcularPrecio());
            }

            @Override
            public Producto fromString(String s) {
                return null;
            }
        });

        spnCantidad.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));

        colCant.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().getCantidad())));
        colProducto.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getProducto().getNombre()));
        colSubtotal.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%.2f", c.getValue().subtotal())));

        cmbTipo.getSelectionModel().selectedItemProperty().addListener((o, a, b) -> mostrarCampos(b));
        cmbTipo.getSelectionModel().selectFirst();
        mostrarCampos(cmbTipo.getValue());

        refrescar();
    }

    private void mostrarCampos(String tipo) {
        pnlMesa.setVisible("Mesa".equals(tipo));
        pnlMesa.setManaged("Mesa".equals(tipo));
        pnlVentanilla.setVisible("Ventanilla".equals(tipo));
        pnlVentanilla.setManaged("Ventanilla".equals(tipo));
        pnlDomicilio.setVisible("Domicilio".equals(tipo));
        pnlDomicilio.setManaged("Domicilio".equals(tipo));
    }

    @FXML
    private void agregar() {
        Producto producto = cmbProducto.getValue();
        if (producto == null) {
            avisar("Selecciona un producto.");
            return;
        }
        int cantidad = spnCantidad.getValue();
        try {
            detalles.add(new DetallePedido(producto, cantidad));
        } catch (CantidadInvalidaException ex) {
            avisar(ex.getMessage());
            return;
        }
        refrescar();
    }

    @FXML
    private void quitar() {
        DetallePedido d = tblDetalles.getSelectionModel().getSelectedItem();
        if (d == null) {
            avisar("Selecciona una línea del detalle.");
            return;
        }
        detalles.remove(d);
        refrescar();
    }

    @FXML
    private void cancelar() {
        resultado = null;
        cerrar();
    }

    @FXML
    private void crear() {
        if (detalles.isEmpty()) {
            avisar("El pedido necesita al menos un producto.");
            return;
        }
        Cliente cliente = cmbCliente.getValue();
        if (cliente == null) {
            avisar("Selecciona el cliente.");
            return;
        }

        Pedido pedido = construir(cliente);
        if (pedido == null) {
            return;
        }
        for (DetallePedido d : detalles) {
            pedido.agregarDetalle(d);
        }
        resultado = pedido;
        cerrar();
    }

    private Pedido construir(Cliente cliente) {
        String tipo = cmbTipo.getValue();
        int id = Datos.nuevoPedido();
        LocalDateTime ahora = LocalDateTime.now();

        if ("Mesa".equals(tipo)) {
            Mesa mesa = cmbMesa.getValue();
            if (mesa == null) {
                avisar("Selecciona una mesa libre.");
                return null;
            }
            return new PedidoMesa(id, ahora, cliente, mesa);
        }

        if ("Ventanilla".equals(tipo)) {
            String nombre = txtNombreRecoge.getText().trim();
            int turno = entero(txtTurno.getText(), "turno");
            if (nombre.isEmpty() || turno < 0) {
                avisar("Nombre de quien recoge y turno son obligatorios.");
                return null;
            }
            return new PedidoVentanilla(id, ahora, cliente, nombre, turno);
        }

        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();
        Repartidor repartidor = cmbRepartidor.getValue();
        double envio = decimal(txtCostoEnvio.getText(), "costo de envío");
        if (direccion.isEmpty() || telefono.isEmpty() || repartidor == null || envio < 0) {
            avisar("Dirección, teléfono, repartidor y costo de envío son obligatorios.");
            return null;
        }
        return new PedidoDomicilio(id, ahora, cliente, direccion, telefono, repartidor, envio);
    }

    private int entero(String texto, String campo) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            avisar("El " + campo + " debe ser un número entero.");
            return -1;
        }
    }

    private double decimal(String texto, String campo) {
        try {
            return Double.parseDouble(texto.trim());
        } catch (NumberFormatException ex) {
            avisar("El " + campo + " debe ser un número.");
            return -1;
        }
    }

    private void refrescar() {
        tblDetalles.setItems(FXCollections.observableArrayList(detalles));

        double subtotal = 0;
        for (DetallePedido d : detalles) {
            subtotal += d.subtotal();
        }
        double total = subtotal + subtotal * IMPUESTO;

        lblSubtotal.setText(String.format("Subtotal  L. %.2f", subtotal));
        lblTotal.setText(String.format("Total  L. %.2f", total));
    }

    private void cerrar() {
        Stage stage = (Stage) lblTotal.getScene().getWindow();
        stage.close();
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("DubSnacks");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public Pedido getResultado() {
        return resultado;
    }
}
