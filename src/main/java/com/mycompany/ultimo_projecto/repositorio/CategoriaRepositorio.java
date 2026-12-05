package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.Categoria;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class CategoriaRepositorio {

    private static final Path ARCHIVO = Paths.get("categorias.txt");

    public static List<Categoria> listar() throws IOException {
        List<Categoria> lista = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(ARCHIVO)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 3) {
                continue;
            }
            /*
             * new Categoria(
             *   1. id: int
             *   2. nombre: String
             *   3. activa: boolean
             * )
             */
            lista.add(new Categoria(RepositorioUtil.aInt(p[0]), p[1],
                    Boolean.parseBoolean(p[2].trim())));
        }
        return lista;
    }

    public static void guardarTodos(List<Categoria> categorias) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Categoria c : categorias) {
                        lineas.add(c.getId() + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(c.getNombre()) + RepositorioUtil.SEP
                    + c.isActiva());
        }
        Files.write(ARCHIVO, lineas);
    }
}
