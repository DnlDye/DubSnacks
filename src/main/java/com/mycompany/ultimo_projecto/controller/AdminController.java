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
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

/**
 * Controlador de administración: catálogo, mesas, clientes, usuarios y facturas.
 *
 * @author Daniel Andres Dubon
 * @version 1.0
 */
public class AdminController {

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML
    private TableView<Producto> tblProductos;
    @FXML
    private TableColumn<Producto, String> colProdNombre;
    @FXML
    private TableColumn<Producto, String> colProdCategoria;
    @FXML
    private TableColumn<Producto, String> colProdPrecio;
    @FXML
    private TableColumn<Producto, String> colProdDisponible;

    @FXML
    private TableView<Categoria> tblCategorias;
    @FXML
    private TableColumn<Categoria, String> colCatNombre;
    @FXML
    private TableColumn<Categoria, String> colCatActiva;

    @FXML
    private TableView<Mesa> tblMesas;
    @FXML
    private TableColumn<Mesa, String> colMesaNumero;
    @FXML
    private TableColumn<Mesa, String> colMesaCapacidad;
    @FXML
    private TableColumn<Mesa, String> colMesaEstado;

    @FXML
    private TableView<Cliente> tblClientes;
    @FXML
    private TableColumn<Cliente, String> colCliNombre;
    @FXML
    private TableColumn<Cliente, String> colCliTelefono;
    @FXML
    private TableColumn<Cliente, String> colCliDireccion;

    @FXML
    private TableView<Usuario> tblUsuarios;
    @FXML
    private TableColumn<Usuario, String> colUsuLogin;
    @FXML
    private TableColumn<Usuario, String> colUsuNombre;
    @FXML
    private TableColumn<Usuario, String> colUsuRol;

    @FXML
    private TableView<Factura> tblFacturas;
    @FXML
    private TableColumn<Factura, String> colFacNumero;
    @FXML
    private TableColumn<Factura, String> colFacPedido;
    @FXML
    private TableColumn<Factura, String> colFacMetodo;
    @FXML
    private TableColumn<Factura, String> colFacTotal;
    @FXML
    private TableColumn<Factura, String> colFacFecha;

    @FXML
    private Label lblVentasHoy;

    @FXML
    private void initialize() {
        colProdNombre.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colProdCategoria.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCategoria().getNombre()));
        colProdPrecio.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%.2f", c.getValue().calcularPrecio())));
        colProdDisponible.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().isDisponible() ? "Si" : "No"));

        colCatNombre.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colCatActiva.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().isActiva() ? "Si" : "No"));

        colMesaNumero.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().getNumero())));
        colMesaCapacidad.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().getCapacidad())));
        colMesaEstado.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getEstado().name()));

        colCliNombre.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colCliTelefono.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTelefono()));
        colCliDireccion.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getDireccion()));

        colUsuLogin.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getUsuario()));
        colUsuNombre.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colUsuRol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getRol().name()));

        colFacNumero.setCellValueFactory(c -> new ReadOnlyStringWrapper("#" + c.getValue().getNumero()));
        colFacPedido.setCellValueFactory(c -> new ReadOnlyStringWrapper("#" + c.getValue().getPedido().getId()));
        colFacMetodo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getMetodoPago().name()));
        colFacTotal.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%.2f", c.getValue().getTotal())));
        colFacFecha.setCellValueFactory(c -> new ReadOnlyStringWrapper(FECHA.format(c.getValue().getFecha())));

        recargar();
    }

    @FXML
    private void recargar() {
        tblProductos.setItems(FXCollections.observableArrayList(Datos.productos));
        tblCategorias.setItems(FXCollections.observableArrayList(Datos.categorias));
        tblMesas.setItems(FXCollections.observableArrayList(Datos.mesas));
        tblClientes.setItems(FXCollections.observableArrayList(Datos.clientes));
        tblUsuarios.setItems(FXCollections.observableArrayList(Datos.usuarios));
        tblFacturas.setItems(FXCollections.observableArrayList(Datos.facturas));

        double ventas = 0;
        for (Factura f : Datos.facturas) {
            ventas += f.getTotal();
        }
        lblVentasHoy.setText(String.format("Ventas: L. %.2f", ventas));
    }

    @FXML
    private void nuevoProducto() {
        FXMLLoader loader = cargarFxml("admin_nuevo/producto");
        if (loader == null) {
            return;
        }
        mostrar(loader, "Nuevo producto");
        FormProductoController control = loader.getController();
        if (control.getResultado() == null) {
            return;
        }
        Datos.productos.add(control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void editarProducto() {
        Producto seleccionado = tblProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            avisar("Selecciona un producto de la tabla.");
            return;
        }
        FXMLLoader loader = cargarFxml("admin_editar/producto");
        if (loader == null) {
            return;
        }
        FormProductoController control = loader.getController();
        control.cargar(seleccionado);
        mostrar(loader, "Editar producto");
        if (control.getResultado() == null) {
            return;
        }
        int indice = Datos.productos.indexOf(seleccionado);
        Datos.productos.set(indice, control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void nuevaCategoria() {
        FXMLLoader loader = cargarFxml("admin_nuevo/categoria");
        if (loader == null) {
            return;
        }
        mostrar(loader, "Nueva categoria");
        FormCategoriaController control = loader.getController();
        if (control.getResultado() == null) {
            return;
        }
        Datos.categorias.add(control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void editarCategoria() {
        Categoria seleccionada = tblCategorias.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            avisar("Selecciona una categoria de la tabla.");
            return;
        }
        FXMLLoader loader = cargarFxml("admin_editar/categoria");
        if (loader == null) {
            return;
        }
        FormCategoriaController control = loader.getController();
        control.cargar(seleccionada);
        mostrar(loader, "Editar categoria");
        if (control.getResultado() == null) {
            return;
        }
        int indice = Datos.categorias.indexOf(seleccionada);
        Datos.categorias.set(indice, control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void nuevaMesa() {
        FXMLLoader loader = cargarFxml("admin_nuevo/mesa");
        if (loader == null) {
            return;
        }
        mostrar(loader, "Nueva mesa");
        FormMesaController control = loader.getController();
        if (control.getResultado() == null) {
            return;
        }
        Datos.mesas.add(control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void editarMesa() {
        Mesa seleccionada = tblMesas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            avisar("Selecciona una mesa de la tabla.");
            return;
        }
        if (seleccionada.getEstado() != EstadoMesa.LIBRE) {
            avisar("La mesa esta ocupada o reservada: no se edita ahora.");
            return;
        }
        FXMLLoader loader = cargarFxml("admin_editar/mesa");
        if (loader == null) {
            return;
        }
        FormMesaController control = loader.getController();
        control.cargar(seleccionada);
        mostrar(loader, "Editar mesa");
        if (control.getResultado() == null) {
            return;
        }
        int indice = Datos.mesas.indexOf(seleccionada);
        Datos.mesas.set(indice, control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void nuevoCliente() {
        FXMLLoader loader = cargarFxml("admin_nuevo/cliente");
        if (loader == null) {
            return;
        }
        mostrar(loader, "Nuevo cliente");
        FormClienteController control = loader.getController();
        if (control.getResultado() == null) {
            return;
        }
        Datos.clientes.add(control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void editarCliente() {
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            avisar("Selecciona un cliente de la tabla.");
            return;
        }
        FXMLLoader loader = cargarFxml("admin_editar/cliente");
        if (loader == null) {
            return;
        }
        FormClienteController control = loader.getController();
        control.cargar(seleccionado);
        mostrar(loader, "Editar cliente");
        if (control.getResultado() == null) {
            return;
        }
        int indice = Datos.clientes.indexOf(seleccionado);
        Datos.clientes.set(indice, control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void nuevoRepartidor() {
        FXMLLoader loader = cargarFxml("admin_nuevo/repartidor");
        if (loader == null) {
            return;
        }
        mostrar(loader, "Nuevo repartidor");
        FormRepartidorController control = loader.getController();
        if (control.getResultado() == null) {
            return;
        }
        Datos.repartidores.add(control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void nuevoUsuario() {
        FXMLLoader loader = cargarFxml("admin_nuevo/usuario");
        if (loader == null) {
            return;
        }
        mostrar(loader, "Nuevo usuario");
        FormUsuarioController control = loader.getController();
        if (control.getResultado() == null) {
            return;
        }
        Datos.usuarios.add(control.getResultado());
        guardar();
        recargar();
    }

    @FXML
    private void editarUsuario() {
        Usuario seleccionado = tblUsuarios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            avisar("Selecciona un usuario de la tabla.");
            return;
        }
        FXMLLoader loader = cargarFxml("admin_editar/usuario");
        if (loader == null) {
            return;
        }
        FormUsuarioController control = loader.getController();
        control.cargar(seleccionado);
        mostrar(loader, "Editar usuario");
        if (control.getResultado() == null) {
            return;
        }
        int indice = Datos.usuarios.indexOf(seleccionado);
        Datos.usuarios.set(indice, control.getResultado());
        guardar();
        recargar();
    }

    private FXMLLoader cargarFxml(String ruta) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(ruta + ".fxml"));
            loader.load();
            return loader;
        } catch (IOException ex) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("DubSnacks");
            alerta.setHeaderText("No se pudo abrir el formulario");
            alerta.setContentText(ex.getMessage());
            alerta.showAndWait();
            return null;
        }
    }

    private void mostrar(FXMLLoader loader, String titulo) {
        Stage dialogo = new Stage();
        dialogo.initModality(Modality.APPLICATION_MODAL);
        dialogo.initOwner(tblProductos.getScene().getWindow());
        dialogo.setTitle("DubSnacks - " + titulo);
        dialogo.setScene(new Scene(loader.getRoot()));
        dialogo.showAndWait();
    }

    private void guardar() {
        try {
            Datos.guardarTodo();
        } catch (IOException ex) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("DubSnacks");
            alerta.setHeaderText("No se pudo guardar");
            alerta.setContentText(ex.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void toggleCategoria() {
        Categoria categoria = tblCategorias.getSelectionModel().getSelectedItem();
        if (categoria == null) {
            avisar("Selecciona una categoria de la tabla.");
            return;
        }
        if (categoria.isActiva()) {
            categoria.desactivar();
        } else {
            categoria.activar();
        }
        guardar();
        recargar();
    }

    @FXML
    private void eliminarProducto() {
        Producto producto = tblProductos.getSelectionModel().getSelectedItem();
        if (producto == null) {
            avisar("Selecciona un producto de la tabla.");
            return;
        }
        if (productoEnUso(producto)) {
            avisar("No se puede eliminar: aparece en pedidos ya registrados.");
            return;
        }
        if (!confirmar("Eliminar el producto '" + producto.getNombre() + "'?")) {
            return;
        }
        Datos.productos.removeIf(p -> p.getId() == producto.getId());
        guardar();
        recargar();
    }

    @FXML
    private void eliminarMesa() {
        Mesa mesa = tblMesas.getSelectionModel().getSelectedItem();
        if (mesa == null) {
            avisar("Selecciona una mesa de la tabla.");
            return;
        }
        if (mesa.getEstado() != EstadoMesa.LIBRE) {
            avisar("La mesa esta ocupada o reservada.");
            return;
        }
        for (Pedido pedido : Datos.pedidos) {
            if (pedido instanceof PedidoMesa && ((PedidoMesa) pedido).getMesa().getNumero() == mesa.getNumero()) {
                avisar("No se puede eliminar: la mesa tiene pedidos registrados.");
                return;
            }
        }
        if (!confirmar("Eliminar la mesa " + mesa.getNumero() + "?")) {
            return;
        }
        Datos.mesas.removeIf(m -> m.getNumero() == mesa.getNumero());
        guardar();
        recargar();
    }

    @FXML
    private void eliminarUsuario() {
        Usuario usuario = tblUsuarios.getSelectionModel().getSelectedItem();
        if (usuario == null) {
            avisar("Selecciona un usuario de la tabla.");
            return;
        }
        Usuario conectado = App.getUsuario();
        if (conectado != null && conectado.getId() == usuario.getId()) {
            avisar("No podes eliminar el usuario con el que estas conectado.");
            return;
        }
        if (!confirmar("Eliminar el usuario '" + usuario.getUsuario() + "'?")) {
            return;
        }
        Datos.usuarios.removeIf(u -> u.getId() == usuario.getId());
        guardar();
        recargar();
    }

    private boolean productoEnUso(Producto producto) {
        for (Pedido pedido : Datos.pedidos) {
            for (DetallePedido detalle : pedido.getDetalles()) {
                if (detalle.getProducto().getId() == producto.getId()) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("DubSnacks");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        return alerta.showAndWait().filter(b -> b == ButtonType.OK).isPresent();
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("DubSnacks");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    private void pendiente() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Administración");
        alerta.setHeaderText(null);
        alerta.setContentText("Acción pendiente de implementar.");
        alerta.showAndWait();
    }

    @FXML
    private void volverDashboard() {
        try {
            App.setRoot("dashboard");
        } catch (IOException ex) {
            pendiente();
        }
    }
}
