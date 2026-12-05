package com.mycompany.ultimo_projecto.modelo;

import com.mycompany.ultimo_projecto.repositorio.CategoriaRepositorio;
import com.mycompany.ultimo_projecto.repositorio.ClienteRepositorio;
import com.mycompany.ultimo_projecto.repositorio.FacturaRepositorio;
import com.mycompany.ultimo_projecto.repositorio.MesaRepositorio;
import com.mycompany.ultimo_projecto.repositorio.OrdenCocinaRepositorio;
import com.mycompany.ultimo_projecto.repositorio.PedidoRepositorio;
import com.mycompany.ultimo_projecto.repositorio.ProductoRepositorio;
import com.mycompany.ultimo_projecto.repositorio.RepartidorRepositorio;
import com.mycompany.ultimo_projecto.repositorio.UsuarioRepositorio;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Daniel Andres Dubon
 */
public class Datos {

    public static final List<Usuario> usuarios = new ArrayList<>();
    public static final List<Categoria> categorias = new ArrayList<>();
    public static final List<Producto> productos = new ArrayList<>();
    public static final List<Mesa> mesas = new ArrayList<>();
    public static final List<Cliente> clientes = new ArrayList<>();
    public static final List<Repartidor> repartidores = new ArrayList<>();
    public static final List<Pedido> pedidos = new ArrayList<>();
    public static final List<Factura> facturas = new ArrayList<>();
    public static final List<OrdenCocina> ordenes = new ArrayList<>();

    private static int siguienteFactura = 1;
    private static int siguienteOrden = 1;
    private static int siguientePedido = 1;

    static {
        cargar();
    }

    public static void inicializar() {
    }
    private static void cargar() {
        try {
            categorias.addAll(CategoriaRepositorio.listar());
            productos.addAll(ProductoRepositorio.listar(categorias));
            clientes.addAll(ClienteRepositorio.listar());
            repartidores.addAll(RepartidorRepositorio.listar());
            mesas.addAll(MesaRepositorio.listar());
            usuarios.addAll(UsuarioRepositorio.listar());
            pedidos.addAll(PedidoRepositorio.listar(clientes, mesas, repartidores, productos));
            facturas.addAll(FacturaRepositorio.listar(pedidos));
            ordenes.addAll(OrdenCocinaRepositorio.listar(pedidos));

            if (usuarios.isEmpty()) {
                sembrar();
                guardarTodo();
            }

            siguientePedido = maxPedido() + 1;
            siguienteFactura = maxFactura() + 1;
            siguienteOrden = maxOrden() + 1;
        } catch (IOException ex) {
            System.err.println("No se pudieron cargar los datos: " + ex.getMessage());
        }
    }
    public static void guardarTodo() throws IOException {
        guardarCategorias();
        guardarProductos();
        guardarClientes();
        guardarRepartidores();
        guardarMesas();
        guardarUsuarios();
        guardarPedidos();
        guardarFacturas();
        guardarOrdenes();
    }

    public static void guardarCategorias() throws IOException {
        CategoriaRepositorio.guardarTodos(categorias);
    }

    public static void guardarProductos() throws IOException {
        ProductoRepositorio.guardarTodos(productos);
    }

    public static void guardarClientes() throws IOException {
        ClienteRepositorio.guardarTodos(clientes);
    }

    public static void guardarRepartidores() throws IOException {
        RepartidorRepositorio.guardarTodos(repartidores);
    }

    public static void guardarMesas() throws IOException {
        MesaRepositorio.guardarTodos(mesas);
    }

    public static void guardarUsuarios() throws IOException {
        UsuarioRepositorio.guardarTodos(usuarios);
    }

    public static void guardarPedidos() throws IOException {
        PedidoRepositorio.guardarTodos(pedidos);
    }

    public static void guardarFacturas() throws IOException {
        FacturaRepositorio.guardarTodos(facturas);
    }

    public static void guardarOrdenes() throws IOException {
        OrdenCocinaRepositorio.guardarTodos(ordenes);
    }
    public static int nuevaFactura() {
        return siguienteFactura++;
    }

    public static int nuevaOrden() {
        return siguienteOrden++;
    }

    public static int nuevoPedido() {
        return siguientePedido++;
    }

    public static List<Pedido> pendientes() {
        List<Pedido> salida = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (p.getEstado() == EstadoPedido.PENDIENTE_PAGO) {
                salida.add(p);
            }
        }
        return salida;
    }

    private static int maxPedido() {
        int max = 0;
        for (Pedido p : pedidos) {
            max = Math.max(max, p.getId());
        }
        return max;
    }

    private static int maxFactura() {
        int max = 0;
        for (Factura f : facturas) {
            max = Math.max(max, f.getNumero());
        }
        return max;
    }

    private static int maxOrden() {
        int max = 0;
        for (OrdenCocina o : ordenes) {
            max = Math.max(max, o.getNumero());
        }
        return max;
    }
    private static void sembrar() {
        usuarios.add(new Usuario(1, "Daniel Dubon", "admin", "admin123", Rol.ADMINISTRADOR));
        usuarios.add(new Usuario(2, "Caja 1", "cajero", "caja123", Rol.CAJERO));
        usuarios.add(new Usuario(3, "Cocina 1", "cocina", "cocina123", Rol.COCINERO));
        usuarios.add(new Usuario(4, "Demo", "demo", "demo123", Rol.SI_BRO_ESTE_ROL_EXISTE_Y_TIENE_ACCESO_A_TODO));
    }
}
