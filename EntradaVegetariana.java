/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * EntradaVegetariana
 */
public class EntradaVegetariana implements Entrada {
    private String nombre;
    
    public EntradaVegetariana() {
        this.nombre = "Ensalada Caprese";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Entrada Vegetariana: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
