/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class DetallePedido {
    final private Producto producto;
    private int cantidad;
    
    public DetallePedido(Producto producto, int cantidad) throws CantidadInvalidaException {
    if (cantidad <= 0) {
        throw new CantidadInvalidaException(cantidad);
    }
    this.producto = producto;
    this.cantidad = cantidad;
    }
    

    
    public double subtotal () {
        return cantidad * producto.calcularPrecio();
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

}
