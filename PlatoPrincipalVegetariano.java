/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * PlatoPrincipalVegetariano
 */
public class PlatoPrincipalVegetariano implements PlatoPrincipal {
    private String nombre;
    
    public PlatoPrincipalVegetariano() {
        this.nombre = "Lasaña de Vegetales";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Plato Principal Vegetariano: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
