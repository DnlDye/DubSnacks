/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ultimo_projecto.modelo;

/**
 *
 * @author ddubon
 */
public class Usuario {
    final private int id;
    final private String nombre;
    final private String usuario;
    final private String clave;
    final private Rol rol;

    public Usuario(int id, String nombre, String usuario, String clave, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.clave = clave;
        this.rol = rol;
    }

    public boolean iniciarSesion(String u, String c) {
        return usuario.equals(u) && clave.equals(c);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getClave() {
        return clave;
    }

    public Rol getRol() {
        return rol;
    }
}
