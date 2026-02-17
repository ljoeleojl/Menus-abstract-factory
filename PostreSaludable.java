/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * PostreSaludable
 */
public class PostreSaludable implements Postre {
    private String nombre;
    
    public PostreSaludable() {
        this.nombre = "Yogurt Griego con Frutas";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Postre Saludable: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
