package com.mycompany.menus;
/**
 * Interfaz GestionMenus (Abstract Factory)
 */
public interface GestionMenus {
    Entrada crearEntrada();
    PlatoPrincipal crearPlatoPrincipal();
    Bebida crearBebida();
    Postre crearPostre();

}