/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Cliente {
    final private int id;
    final private String nombre;
    final private String telefono;
    final private String direccion;
    
    public Cliente (int id, String nombre, String telefono, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }
    
    public int getId () {
        return id;
    }
    
    public String getNombre () {
        return nombre;
    }
    
    public String getTelefono () {
        return telefono;
    }
    
    public String getDireccion () {
        return direccion;
    }
}
