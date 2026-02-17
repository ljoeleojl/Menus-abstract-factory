/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * BebidaVegetariana
 */
public class BebidaVegetariana implements Bebida {
    private String nombre;
    
    public BebidaVegetariana() {
        this.nombre = "Jugo Natural";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Bebida Vegetariana: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
