package com.mycompany.ultimo_projecto.modelo;

/**
 * Se lanza cuando una cantidad de producto no es un entero positivo.
 *
 * @author ddubon
 */
public class CantidadInvalidaException extends Exception {

    private static final long serialVersionUID = 1L;

    public CantidadInvalidaException(int cantidad) {
        super("La cantidad debe ser mayor que cero (recibido: " + cantidad + ")");
    }
}
