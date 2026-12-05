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
public class PedidoDomicilio extends Pedido {
    final private String direccion;
    final private String telefono;
    final private Repartidor repartidor;
    final private double costoEnvio;

    public PedidoDomicilio(int id, LocalDateTime fecha, Cliente cliente,
            String direccion, String telefono, Repartidor repartidor, double costoEnvio) {
        super(id, fecha, cliente);
        this.direccion = direccion;
        this.telefono = telefono;
        this.repartidor = repartidor;
        this.costoEnvio = costoEnvio;
    }
    
    @Override
    public double total() {
        return super.total() + costoEnvio;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public double getCostoEnvio() {
        return costoEnvio;
    }
}
