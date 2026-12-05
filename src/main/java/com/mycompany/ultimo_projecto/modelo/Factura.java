/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

import java.time.LocalDateTime;

/**
 *
 * @author ddubon
 */
public class Factura {
    final private int numero;
    final private LocalDateTime fecha;
    final private MetodoPago metodoPago;
    final private double subtotal;
    final private double impuesto;
    final private double total;
    final private Pedido pedido;

    public Factura(int numero, LocalDateTime fecha, MetodoPago metodoPago,
            double subtotal, double impuesto, double total, Pedido pedido) {
        this.numero = numero;
        this.fecha = fecha;
        this.metodoPago = metodoPago;
        this.subtotal = subtotal;
        this.impuesto = impuesto;
        this.total = total;
        this.pedido = pedido;
    }

    public void anular() {
    }

    public int getNumero() {
        return numero;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public double getTotal() {
        return total;
    }
    
    public Pedido getPedido() {
        return pedido;
    }
}
