/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Combo extends Producto {
    private final double descuento;

    public Combo(int id, String nombre, String descripcion, double precio, boolean disponible, Categoria categoria, double descuento) {
        super(id, nombre, descripcion, precio, disponible, categoria);
        this.descuento = descuento;
    }

    @Override
    public double calcularPrecio() {
        return super.calcularPrecio() * (1 - descuento);
    }

    public double getDescuento() {
        return descuento;
    }
}
