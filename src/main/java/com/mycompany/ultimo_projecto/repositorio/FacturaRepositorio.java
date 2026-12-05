package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.Factura;
import com.mycompany.ultimo_projecto.modelo.MetodoPago;
import com.mycompany.ultimo_projecto.modelo.Pedido;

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
public class FacturaRepositorio {

    private static final Path ARCHIVO = Paths.get("facturas.txt");

    public static List<Factura> listar(List<Pedido> pedidos) throws IOException {
        List<Factura> lista = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(ARCHIVO)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 7) {
                continue;
            }
            Pedido pedido = buscarPedido(pedidos, RepositorioUtil.aInt(p[6]));
            /*
             * new Factura(
             *   1. numero: int
             *   2. fecha: LocalDateTime
             *   3. metodoPago: MetodoPago
             *   4. subtotal: double
             *   5. impuesto: double
             *   6. total: double
             * )
             */
            lista.add(new Factura(
                    RepositorioUtil.aInt(p[0]),
                    LocalDateTime.parse(p[1].trim()),
                    metodo(p[2]),
                    RepositorioUtil.aDouble(p[3]),
                    RepositorioUtil.aDouble(p[4]),
                    RepositorioUtil.aDouble(p[5]),
                    pedido));
        }
        return lista;
    }

    private static MetodoPago metodo(String texto) {
        try {
            return MetodoPago.valueOf(texto.trim());
        } catch (IllegalArgumentException e) {
            return MetodoPago.EFECTIVO;
        }
    }

    private static Pedido buscarPedido(List<Pedido> pedidos, int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static void guardarTodos(List<Factura> facturas) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Factura f : facturas) {
            int pedidoId = f.getPedido() == null ? 0 : f.getPedido().getId();
                        lineas.add(f.getNumero() + RepositorioUtil.SEP
                    + f.getFecha() + RepositorioUtil.SEP
                    + f.getMetodoPago().name() + RepositorioUtil.SEP
                    + f.getSubtotal() + RepositorioUtil.SEP
                    + f.getImpuesto() + RepositorioUtil.SEP
                    + f.getTotal() + RepositorioUtil.SEP
                    + pedidoId);
        }
        Files.write(ARCHIVO, lineas);
    }
}
