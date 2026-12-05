package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.Categoria;
import com.mycompany.ultimo_projecto.modelo.Producto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class ProductoRepositorio {

    private static final Path ARCHIVO = Paths.get("productos.txt");

    public static List<Producto> listar(List<Categoria> categorias) throws IOException {
        List<Producto> lista = new ArrayList<>();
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
            /*
             * new Producto(
             *   1. id: int
             *   2. nombre: String
             *   3. descripcion: String
             *   4. precio: double
             *   5. disponible: boolean
             *   6. categoria: CategoriabuscarCategoria
             * )
             */
            lista.add(new Producto(
                    RepositorioUtil.aInt(p[0]),
                    p[1],
                    p[2],
                    RepositorioUtil.aDouble(p[3]),
                    Boolean.parseBoolean(p[4].trim()),
                    buscarCategoria(categorias, RepositorioUtil.aInt(p[5]))));
        }
        return lista;
    }

    public static Categoria buscarCategoria(List<Categoria> categorias, int id) {
        for (Categoria c : categorias) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public static void guardarTodos(List<Producto> productos) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Producto p : productos) {
            int categoriaId = p.getCategoria() == null ? 0 : p.getCategoria().getId();
                        lineas.add(p.getId() + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(p.getNombre()) + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(p.getDescripcion()) + RepositorioUtil.SEP
                    + p.getPrecio() + RepositorioUtil.SEP
                    + p.isDisponible() + RepositorioUtil.SEP
                    + categoriaId);
        }
        Files.write(ARCHIVO, lineas);
    }
}
