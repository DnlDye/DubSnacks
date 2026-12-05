# DubSnacks

Sistema de pedidos de restaurante — Proyecto Final de Programación Orientada a Objetos (UNAH).
JavaFX + FXML + persistencia en archivos de texto.

## Estructura

```
Ultimo_Projecto/
├── pom.xml
├── nbactions.xml
├── diagrama-clases.svg
├── usuarios.txt
├── categorias.txt
├── productos.txt
├── clientes.txt
├── repartidores.txt
├── mesas.txt
├── pedidos.txt
├── detalles.txt
├── facturas.txt
├── ordenes.txt
└── src/main/
    ├── java/com/mycompany/ultimo_projecto/
    │   ├── App.java
    │   ├── module-info.java
    │   ├── modelo/
    │   │   ├── Categoria.java
    │   │   ├── Cliente.java
    │   │   ├── Repartidor.java
    │   │   ├── Producto.java
    │   │   ├── Combo.java
    │   │   ├── Mesa.java
    │   │   ├── Usuario.java
    │   │   ├── DetallePedido.java
    │   │   ├── Pedido.java
    │   │   ├── PedidoMesa.java
    │   │   ├── PedidoVentanilla.java
    │   │   ├── PedidoDomicilio.java
    │   │   ├── Factura.java
    │   │   ├── OrdenCocina.java
    │   │   ├── Rol.java
    │   │   ├── EstadoMesa.java
    │   │   ├── EstadoPedido.java
    │   │   ├── MetodoPago.java
    │   │   ├── CantidadInvalidaException.java
    │   │   └── Datos.java
    │   ├── controller/
    │   │   ├── LoginController.java
    │   │   ├── DashboardController.java
    │   │   ├── CajaController.java
    │   │   ├── NuevoPedidoController.java
    │   │   ├── CocinaController.java
    │   │   ├── AdminController.java
    │   │   ├── FormCategoriaController.java
    │   │   ├── FormClienteController.java
    │   │   ├── FormRepartidorController.java
    │   │   ├── FormUsuarioController.java
    │   │   ├── FormProductoController.java
    │   │   └── FormMesaController.java
    │   └── repositorio/
    │       ├── RepositorioUtil.java
    │       ├── CategoriaRepositorio.java
    │       ├── ClienteRepositorio.java
    │       ├── RepartidorRepositorio.java
    │       ├── ProductoRepositorio.java
    │       ├── MesaRepositorio.java
    │       ├── UsuarioRepositorio.java
    │       ├── PedidoRepositorio.java
    │       ├── FacturaRepositorio.java
    │       └── OrdenCocinaRepositorio.java
    └── resources/com/mycompany/ultimo_projecto/
        ├── login.fxml
        ├── dashboard.fxml
        ├── caja.fxml
        ├── cocina.fxml
        ├── admin.fxml
        ├── nuevo_pedido.fxml
        ├── admin_nuevo/
        │   ├── categoria.fxml
        │   ├── cliente.fxml
        │   ├── repartidor.fxml
        │   ├── usuario.fxml
        │   ├── producto.fxml
        │   └── mesa.fxml
        ├── admin_editar/
        │   ├── categoria.fxml
        │   ├── cliente.fxml
        │   ├── repartidor.fxml
        │   ├── usuario.fxml
        │   ├── producto.fxml
        │   └── mesa.fxml
        └── Style/
            ├── palette.css
            ├── pad.css
            ├── font.css
            ├── tableview.css
            ├── listview.css
            ├── combobox.css
            ├── tabpane.css
            ├── splitpane.css
            ├── spinner.css
            └── slider.css
```

## Usuarios

| Usuario | Clave | Rol |
| :--- | :--- | :--- |
| `admin` | `admin123` | ADMINISTRADOR |
| `cajero` | `caja123` | CAJERO |
| `cocina` | `cocina123` | COCINERO |
| `demo` | `demo123` | SI_BRO_ESTE_ROL_EXISTE_Y_TIENE_ACCESO_A_TODO |
