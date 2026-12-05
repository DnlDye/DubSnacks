package com.mycompany.ultimo_projecto.repositorio;

import com.mycompany.ultimo_projecto.modelo.EstadoMesa;
import com.mycompany.ultimo_projecto.modelo.Mesa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ddubon
 */
public class MesaRepositorio {

    private static final Path ARCHIVO = Paths.get("mesas.txt");

    public static List<Mesa> listar() throws IOException {
        List<Mesa> lista = new ArrayList<>();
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
             * new Mesa(
             *   1. numero: int
             *   2. capacidad: int
             *   3. estado: EstadoMesa
             * )
             */
            lista.add(new Mesa(RepositorioUtil.aInt(p[0]), RepositorioUtil.aInt(p[1]),
                    estado(p[2])));
        }
        return lista;
    }

    public static Mesa buscarPorNumero(List<Mesa> mesas, int numero) {
        for (Mesa m : mesas) {
            if (m.getNumero() == numero) {
                return m;
            }
        }
        return null;
    }

    private static EstadoMesa estado(String texto) {
        try {
            return EstadoMesa.valueOf(texto.trim());
        } catch (IllegalArgumentException e) {
            return EstadoMesa.LIBRE;
        }
    }

    public static void guardarTodos(List<Mesa> mesas) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Mesa m : mesas) {
                        lineas.add(m.getNumero() + RepositorioUtil.SEP
                    + m.getCapacidad() + RepositorioUtil.SEP
                    + m.getEstado().name());
        }
        Files.write(ARCHIVO, lineas);
    }
}
