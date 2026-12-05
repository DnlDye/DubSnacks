package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.Cliente;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class ClienteRepositorio {

    private static final Path ARCHIVO = Paths.get("clientes.txt");

    public static List<Cliente> listar() throws IOException {
        List<Cliente> lista = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(ARCHIVO)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 4) {
                continue;
            }
            /*
             * new Cliente(
             *   1. id: int
             *   2. nombre: String
             *   3. telefono: String
             *   4. direccion: String
             * )
             */
            lista.add(new Cliente(RepositorioUtil.aInt(p[0]), p[1], p[2], p[3]));
        }
        return lista;
    }

    public static void guardarTodos(List<Cliente> clientes) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Cliente c : clientes) {
                        lineas.add(c.getId() + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(c.getNombre()) + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(c.getTelefono()) + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(c.getDireccion()));
        }
        Files.write(ARCHIVO, lineas);
    }
}
