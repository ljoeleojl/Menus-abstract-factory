/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * BebidaGourmet
 */
public class BebidaGourmet implements Bebida {
    private String nombre;
    
    public BebidaGourmet() {
        this.nombre = "Vino Tinto Reserva";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Bebida Gourmet: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
