/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Categoria {
    private final int id;
    private final String nombre;
    private boolean activa;
    
    public Categoria (int id, String nombre, boolean activa) {
        this.id = id;
        this.nombre = nombre;
        this.activa = activa;
    }
    
    public void activar() {
        activa = true;
    }
    
    public void desactivar() {
        activa = false;
    }
    
    public int getId() { return id; }
    
    public String getNombre() { return nombre; }
    
    public boolean isActiva() { return activa; }
}
