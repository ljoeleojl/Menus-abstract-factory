/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * EntradaSaludable
 */
public class EntradaSaludable implements Entrada {
    private String nombre;
    
    public EntradaSaludable() {
        this.nombre = "Bowl de Quinoa";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Entrada Saludable: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}
