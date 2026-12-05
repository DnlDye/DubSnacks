package com.mycompany.ultimo_projecto.repositorio;

/**
 * @author ddubon
 */
public final class RepositorioUtil {

    public static final String SEP = "&";

    private RepositorioUtil() {
    }

    /** Cambia el separador por un espacio para que un dato no rompa la fila. */
    public static String limpiar(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace(SEP, " ").replace("\n", " ").trim();
    }

    /** Separa una linea conservando los campos vacios del final. */
    public static String[] campos(String linea) {
        return linea.split("&", -1);
    }

    public static int aInt(String valor) {
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static double aDouble(String valor) {
        try {
            return Double.parseDouble(valor.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
