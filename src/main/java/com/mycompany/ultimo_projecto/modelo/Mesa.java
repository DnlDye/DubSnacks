/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Mesa {
    final private int numero;
    final private int capacidad;
    private EstadoMesa estado;

    public Mesa(int numero, int capacidad, EstadoMesa estado) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.estado = estado;
    }

    public EstadoMesa ocupar() {
        estado = EstadoMesa.OCUPADA;
        return estado;
    }

    public EstadoMesa liberar() {
        estado = EstadoMesa.LIBRE;
        return estado;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public EstadoMesa getEstado() {
        return estado;
    }
}
