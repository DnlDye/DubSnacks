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
public class PedidoVentanilla extends Pedido {
    final private String nombreRecoge;
    final private int turno;

    public PedidoVentanilla(int id, LocalDateTime fecha, Cliente cliente, String nombreRecoge, int turno) {
        super(id, fecha, cliente);
        this.nombreRecoge = nombreRecoge;
        this.turno = turno;
    }

    public String getNombreRecoge() {
        return nombreRecoge;
    }

    public int getTurno() {
        return turno;
    }
}
