/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * PlatoPrincipalSaludable
 */
public class PlatoPrincipalSaludable implements PlatoPrincipal {
    private String nombre;
    
    public PlatoPrincipalSaludable() {
        this.nombre = "Salmón a la Plancha";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Plato Principal Saludable: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
