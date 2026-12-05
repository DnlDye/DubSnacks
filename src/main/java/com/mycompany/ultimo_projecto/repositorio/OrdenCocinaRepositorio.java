package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.EstadoPedido;
import com.mycompany.ultimo_projecto.modelo.OrdenCocina;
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
public class OrdenCocinaRepositorio {

    private static final Path ARCHIVO = Paths.get("ordenes.txt");

    public static List<OrdenCocina> listar(List<Pedido> pedidos) throws IOException {
        List<OrdenCocina> lista = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(ARCHIVO)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 6) {
                continue;
            }
            Pedido pedido = buscarPedido(pedidos, RepositorioUtil.aInt(p[1]));
            if (pedido == null) {
                continue;
            }
            /*
             * new OrdenCocina(
             *   1. numero: int
             *   2. pedido: Pedido
             *   3. horaIngreso: LocalDateTime
             * )
             */
            OrdenCocina orden = new OrdenCocina(RepositorioUtil.aInt(p[0]), pedido,
                    LocalDateTime.parse(p[2].trim()));
            if (!p[3].isBlank()) {
                orden.setHoraInicio(LocalDateTime.parse(p[3].trim()));
            }
            if (!p[4].isBlank()) {
                orden.setHoraFin(LocalDateTime.parse(p[4].trim()));
            }
            orden.setEstado(estado(p[5]));
            lista.add(orden);
        }
        return lista;
    }

    private static Pedido buscarPedido(List<Pedido> pedidos, int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static EstadoPedido estado(String texto) {
        try {
            return EstadoPedido.valueOf(texto.trim());
        } catch (IllegalArgumentException e) {
            return EstadoPedido.FACTURADO;
        }
    }

    public static void guardarTodos(List<OrdenCocina> ordenes) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (OrdenCocina o : ordenes) {
            int pedidoId = o.getPedido() == null ? 0 : o.getPedido().getId();
                        lineas.add(o.getNumero() + RepositorioUtil.SEP
                    + pedidoId + RepositorioUtil.SEP
                    + o.getHoraIngreso() + RepositorioUtil.SEP
                    + (o.getHoraInicio() == null ? "" : o.getHoraInicio().toString()) + RepositorioUtil.SEP
                    + (o.getHoraFin() == null ? "" : o.getHoraFin().toString()) + RepositorioUtil.SEP
                    + o.getEstado().name());
        }
        Files.write(ARCHIVO, lineas);
    }
}
