package com.mycompany.menus;
import java.util.Scanner;

/**
 * Clase Cliente que utiliza la fábrica para crear menús
 */
public class Cliente {
    private GestionMenus fabrica;
    private Entrada entrada;
    private PlatoPrincipal platoPrincipal;
    private Bebida bebida;
    private Postre postre;
    
    public Cliente(GestionMenus fabrica) {
        this.fabrica = fabrica;
    }
    
    public void crearMenu() {
        entrada = fabrica.crearEntrada();
        platoPrincipal = fabrica.crearPlatoPrincipal();
        bebida = fabrica.crearBebida();
        postre = fabrica.crearPostre();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE RESTAURANTE ===");
        System.out.println("Seleccione el tipo de menú:");
        System.out.println("1. Menú Vegetariano");
        System.out.println("2. Menú Gourmet");
        System.out.println("3. Menú Saludable");
        System.out.print("Opción: ");
        
        int opcion = scanner.nextInt();
        
        GestionMenus fabrica = null;
        
        switch(opcion) {
            case 1:
                fabrica = new FabricaVegetariana();
                break;
            case 2:
                fabrica = new FabricaGourmet();
                break;
            case 3:
                fabrica = new FabricaSaludable();
                break;
            default:
                System.out.println("Opción inválida");
                scanner.close();
                return;
        }
        
        Cliente cliente = new Cliente(fabrica);
        cliente.crearMenu();
        
        System.out.println("\n=== MENÚ CREADO ===\n");
        
        cliente.entrada.mostrar();
        System.out.println();
        cliente.platoPrincipal.mostrar();
        System.out.println();
        cliente.bebida.mostrar();
        System.out.println();
        cliente.postre.mostrar();
        
        scanner.close();
    }
}