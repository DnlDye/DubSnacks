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
public class PedidoMesa extends Pedido {
    final private Mesa mesa;

    public PedidoMesa(int id, LocalDateTime fecha, Cliente cliente, Mesa mesa) {
        super(id, fecha, cliente);
        this.mesa = mesa;
    }

    public Mesa getMesa() {
        return mesa;
    }
}
