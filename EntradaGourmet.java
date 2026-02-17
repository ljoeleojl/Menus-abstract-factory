/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * EntradaGourmet
 */
public class EntradaGourmet implements Entrada {
    private String nombre;
    
    public EntradaGourmet() {
        this.nombre = "Carpaccio de Salmón";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Entrada Gourmet: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
