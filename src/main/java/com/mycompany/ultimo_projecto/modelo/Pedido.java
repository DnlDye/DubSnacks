/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
/**
 *
 * @author ddubon
 */
public abstract class Pedido {
    final static private double IMPUESTO = 0.15;
    final private int id;
    final private LocalDateTime fecha;
    private EstadoPedido estado;
    final private Cliente cliente;
    private final List<DetallePedido> detalles = new ArrayList<>();
    
    public Pedido (int id, LocalDateTime fecha, Cliente cliente) {
        this.id = id;
        this.fecha = fecha;
        this.estado = EstadoPedido.PENDIENTE_PAGO;
        this.cliente = cliente;
    }
    
    public void agregarDetalle(DetallePedido d) {
        detalles.add(d);
    }

    public double subtotal() {
        double suma = 0;
        for (DetallePedido d : detalles) {
            suma += d.subtotal();
        }
        return suma;
    }

    public double impuesto() {
        return subtotal() * IMPUESTO;
    }

    public double total() {
        return subtotal() + impuesto();
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

}   

