/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Producto {
    final private int id;
    final private String nombre;
    final private String descripcion;
    private double precio;
    final private boolean disponible;
    final private Categoria categoria;

    public Producto(int id, String nombre, String descripcion, double precio, boolean disponible, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.disponible = disponible;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isDisponible() {
        return disponible;
    }
    
    public Categoria getCategoria () {
        return categoria;
    }
    
    public double calcularPrecio() {
        return precio;
    }
}
