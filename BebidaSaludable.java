/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * BebidaSaludable
 */
public class BebidaSaludable implements Bebida {
    private String nombre;
    
    public BebidaSaludable() {
        this.nombre = "Te Verde";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Bebida Saludable: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}