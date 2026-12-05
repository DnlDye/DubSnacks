package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.Repartidor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class RepartidorRepositorio {

    private static final Path ARCHIVO = Paths.get("repartidores.txt");

    public static List<Repartidor> listar() throws IOException {
        List<Repartidor> lista = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(ARCHIVO)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 2) {
                continue;
            }
            /*
             * new Repartidor(
             *   1. nombre: String
             *   2. telefono: String
             * )
             */
            lista.add(new Repartidor(p[0], p[1]));
        }
        return lista;
    }

    public static Repartidor buscarPorNombre(List<Repartidor> lista, String nombre) {
        for (Repartidor r : lista) {
            if (r.getNombre().equalsIgnoreCase(nombre)) {
                return r;
            }
        }
        return null;
    }

    public static void guardarTodos(List<Repartidor> repartidores) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Repartidor r : repartidores) {
                        lineas.add(RepositorioUtil.limpiar(r.getNombre()) + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(r.getTelefono()));
        }
        Files.write(ARCHIVO, lineas);
    }
}
