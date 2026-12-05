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
public class OrdenCocina {
    final private int numero;
    final private Pedido pedido;
    final private LocalDateTime horaIngreso;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private EstadoPedido estado;

    public OrdenCocina(int numero, Pedido pedido, LocalDateTime horaIngreso) {
        this.numero = numero;
        this.pedido = pedido;
        this.horaIngreso = horaIngreso;
        this.estado = EstadoPedido.FACTURADO;
    }

    public void iniciar() {
        horaInicio = LocalDateTime.now();
        estado = EstadoPedido.EN_PREPARACION;
        pedido.setEstado(EstadoPedido.EN_PREPARACION);
    }

    public void setHoraInicio(LocalDateTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setHoraFin(LocalDateTime horaFin) {
        this.horaFin = horaFin;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void terminar() {
        horaFin = LocalDateTime.now();
        estado = EstadoPedido.LISTO;
        pedido.setEstado(EstadoPedido.LISTO);
    }

    public int getNumero() {
        return numero;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public LocalDateTime getHoraIngreso() {
        return horaIngreso;
    }

    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }

    public LocalDateTime getHoraFin() {
        return horaFin;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
}
