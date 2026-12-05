/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Repartidor {
    final private String nombre;
    final private String telefono;
    
    public Repartidor (String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }
    
    public String getNombre () {
        return nombre;
    }
    
    public String getTelefono () {
        return telefono;
    }
}
