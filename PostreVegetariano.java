/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * PostreVegetariano
 */
public class PostreVegetariano implements Postre {
    private String nombre;
    
    public PostreVegetariano() {
        this.nombre = "Tarta de Frutas";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Postre Vegetariano: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
