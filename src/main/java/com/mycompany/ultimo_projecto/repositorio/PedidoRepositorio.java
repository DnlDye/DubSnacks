package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.CantidadInvalidaException;
import com.mycompany.ultimo_projecto.modelo.Cliente;
import com.mycompany.ultimo_projecto.modelo.DetallePedido;
import com.mycompany.ultimo_projecto.modelo.EstadoPedido;
import com.mycompany.ultimo_projecto.modelo.Mesa;
import com.mycompany.ultimo_projecto.modelo.Pedido;
import com.mycompany.ultimo_projecto.modelo.PedidoDomicilio;
import com.mycompany.ultimo_projecto.modelo.PedidoMesa;
import com.mycompany.ultimo_projecto.modelo.PedidoVentanilla;
import com.mycompany.ultimo_projecto.modelo.Producto;
import com.mycompany.ultimo_projecto.modelo.Repartidor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class PedidoRepositorio {

    private static final Path PEDIDOS = Paths.get("pedidos.txt");
    private static final Path DETALLES = Paths.get("detalles.txt");

    public static List<Pedido> listar(List<Cliente> clientes, List<Mesa> mesas,
            List<Repartidor> repartidores, List<Producto> productos) throws IOException {
        List<Pedido> lista = new ArrayList<>();
        if (!Files.exists(PEDIDOS)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(PEDIDOS)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 5) {
                continue;
            }
            Pedido pedido = crear(p, clientes, mesas, repartidores);
            if (pedido == null) {
                continue;
            }
            pedido.setEstado(estado(p[3]));
            lista.add(pedido);
        }
        cargarDetalles(lista, productos);
        return lista;
    }

    private static Pedido crear(String[] p, List<Cliente> clientes, List<Mesa> mesas,
            List<Repartidor> repartidores) {
        String tipo = p[0].trim();
        int id = RepositorioUtil.aInt(p[1]);
        LocalDateTime fecha = LocalDateTime.parse(p[2].trim());
        Cliente cliente = buscarCliente(clientes, RepositorioUtil.aInt(p[4]));

        switch (tipo) {
            case "MESA":
                if (p.length < 6) {
                    return null;
                }
                Mesa mesa = MesaRepositorio.buscarPorNumero(mesas, RepositorioUtil.aInt(p[5]));
                /*
                 * new PedidoMesa(
                 *   1. id: int
                 *   2. fecha: LocalDateTime
                 *   3. cliente: Cliente
                 *   4. mesa: Mesa
                 * )
                 */
                return new PedidoMesa(id, fecha, cliente, mesa);
            case "VENTANILLA":
                if (p.length < 7) {
                    return null;
                }
                /*
                 * new PedidoVentanilla(
                 *   1. id: int
                 *   2. fecha: LocalDateTime
                 *   3. cliente: Cliente
                 *   4. nombreRecoge: String
                 *   5. turno: int
                 * )
                 */
                return new PedidoVentanilla(id, fecha, cliente, p[5], RepositorioUtil.aInt(p[6]));
            case "DOMICILIO":
                if (p.length < 9) {
                    return null;
                }
                Repartidor rep = RepartidorRepositorio.buscarPorNombre(repartidores, p[7]);
                /*
                 * new PedidoDomicilio(
                 *   1. id: int
                 *   2. fecha: LocalDateTime
                 *   3. cliente: Cliente
                 *   4. direccion: String
                 *   5. telefono: String
                 *   6. repartidor: Repartidor
                 *   7. costoEnvio: double
                 * )
                 */
                return new PedidoDomicilio(id, fecha, cliente, p[5], p[6], rep,
                        RepositorioUtil.aDouble(p[8]));
            default:
                return null;
        }
    }

    private static void cargarDetalles(List<Pedido> pedidos, List<Producto> productos)
            throws IOException {
        if (!Files.exists(DETALLES)) {
            return;
        }
        for (String linea : Files.readAllLines(DETALLES)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 3) {
                continue;
            }
            Pedido pedido = buscarPedido(pedidos, RepositorioUtil.aInt(p[0]));
            Producto producto = buscarProducto(productos, RepositorioUtil.aInt(p[1]));
            if (pedido == null || producto == null) {
                continue;
            }
            try {
                pedido.agregarDetalle(new DetallePedido(producto, RepositorioUtil.aInt(p[2])));
            } catch (CantidadInvalidaException e) {
                System.err.println("detalle invalido: " + e.getMessage());
            }
        }
    }

    public static void guardarTodos(List<Pedido> pedidos) throws IOException {
        List<String> lineas = new ArrayList<>();
        List<String> detalles = new ArrayList<>();
        for (Pedido p : pedidos) {
                        lineas.add(aLinea(p));
            for (DetallePedido d : p.getDetalles()) {
                detalles.add(p.getId() + RepositorioUtil.SEP
                        + d.getProducto().getId() + RepositorioUtil.SEP
                        + d.getCantidad());
            }
        }
        Files.write(PEDIDOS, lineas);
        Files.write(DETALLES, detalles);
    }

    private static String aLinea(Pedido p) {
        String base = tipo(p) + RepositorioUtil.SEP
                + p.getId() + RepositorioUtil.SEP
                + p.getFecha() + RepositorioUtil.SEP
                + p.getEstado().name() + RepositorioUtil.SEP
                + (p.getCliente() == null ? 0 : p.getCliente().getId());

        if (p instanceof PedidoMesa) {
            Mesa m = ((PedidoMesa) p).getMesa();
            return base + RepositorioUtil.SEP + (m == null ? 0 : m.getNumero());
        }
        if (p instanceof PedidoVentanilla) {
            PedidoVentanilla v = (PedidoVentanilla) p;
            return base + RepositorioUtil.SEP + RepositorioUtil.limpiar(v.getNombreRecoge())
                    + RepositorioUtil.SEP + v.getTurno();
        }
        PedidoDomicilio d = (PedidoDomicilio) p;
        String rep = d.getRepartidor() == null ? "" : RepositorioUtil.limpiar(d.getRepartidor().getNombre());
        return base + RepositorioUtil.SEP + RepositorioUtil.limpiar(d.getDireccion())
                + RepositorioUtil.SEP + RepositorioUtil.limpiar(d.getTelefono())
                + RepositorioUtil.SEP + rep
                + RepositorioUtil.SEP + d.getCostoEnvio();
    }

    private static String tipo(Pedido p) {
        if (p instanceof PedidoMesa) {
            return "MESA";
        }
        if (p instanceof PedidoVentanilla) {
            return "VENTANILLA";
        }
        return "DOMICILIO";
    }

    private static EstadoPedido estado(String texto) {
        try {
            return EstadoPedido.valueOf(texto.trim());
        } catch (IllegalArgumentException e) {
            return EstadoPedido.PENDIENTE_PAGO;
        }
    }

    private static Cliente buscarCliente(List<Cliente> clientes, int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private static Producto buscarProducto(List<Producto> productos, int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Pedido buscarPedido(List<Pedido> pedidos, int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}
