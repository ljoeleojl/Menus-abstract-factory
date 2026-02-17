/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.menus;
/**
 * PostreGourmet
 */
public class PostreGourmet implements Postre {
    private String nombre;
    
    public PostreGourmet() {
        this.nombre = "Soufflé de Chocolate";
    }
    
    @Override
    public void mostrar() {
        System.out.println("Postre Gourmet: " + nombre);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
}