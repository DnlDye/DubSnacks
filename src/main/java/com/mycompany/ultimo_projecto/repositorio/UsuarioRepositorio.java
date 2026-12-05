package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.Rol;
import com.mycompany.ultimo_projecto.modelo.Usuario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class UsuarioRepositorio {

    private static final Path ARCHIVO = Paths.get("usuarios.txt");

    public static List<Usuario> listar() throws IOException {
        List<Usuario> lista = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return lista;
        }
                    for (String linea : Files.readAllLines(ARCHIVO)) {
            if (linea.isBlank()) {
                continue;
            }
            String[] p = RepositorioUtil.campos(linea);
            if (p.length < 5) {
                continue;
            }
            /*
             * new Usuario(
             *   1. id: int
             *   2. nombre: String
             *   3. usuario: String
             *   4. clave: String
             *   5. rol: Rol
             * )
             */
            lista.add(new Usuario(RepositorioUtil.aInt(p[0]), p[1], p[2], p[3], rol(p[4])));
        }
        return lista;
    }

    private static Rol rol(String texto) {
        try {
            return Rol.valueOf(texto.trim());
        } catch (IllegalArgumentException e) {
            return Rol.CAJERO;
        }
    }

    public static void guardarTodos(List<Usuario> usuarios) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Usuario u : usuarios) {
                        lineas.add(u.getId() + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(u.getNombre()) + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(u.getUsuario()) + RepositorioUtil.SEP
                    + RepositorioUtil.limpiar(u.getClave()) + RepositorioUtil.SEP
                    + u.getRol().name());
        }
        Files.write(ARCHIVO, lineas);
    }
}
