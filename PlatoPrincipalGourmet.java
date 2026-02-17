/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * PlatoPrincipalGourmet
 */
public class PlatoPrincipalGourmet implements PlatoPrincipal {
    private String nombre;
    
    public PlatoPrincipalGourmet() {
        this.nombre = "Filete Mignon";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Plato Principal Gourmet: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}