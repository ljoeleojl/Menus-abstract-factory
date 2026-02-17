package com.mycompany.menus;
/**
 * FabricaVegetariana
 */
public class FabricaVegetariana implements GestionMenus {
    
    @Override
    public Entrada crearEntrada() {
        return new EntradaVegetariana();
    }
    
    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalVegetariano();
    }
    
    @Override
    public Bebida crearBebida() {
        return new BebidaVegetariana();
    }
    
    @Override
    public Postre crearPostre() {
        return new PostreVegetariano();
    }
}