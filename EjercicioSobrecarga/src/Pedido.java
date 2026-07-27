/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author maria
 */
public class Pedido {

    // Método 1: Primer plato + bebida
    public void calcularPedido(String primerPlato, double costoPrimerPlato,
                               String bebida, double costoBebida) {

        double total = costoPrimerPlato + costoBebida;

        System.out.println("Pedido 1");
        System.out.println("Primer plato: " + primerPlato);
        System.out.println("Bebida: " + bebida);
        System.out.println("Total: $" + total);
        System.out.println();
    }

    // Método 2: Primer plato + segundo plato + bebida
    public void calcularPedido(String primerPlato, double costoPrimerPlato,
                               String segundoPlato, double costoSegundoPlato,
                               String bebida, double costoBebida) {

        double total = costoPrimerPlato + costoSegundoPlato + costoBebida;

        System.out.println("Pedido 2");
        System.out.println("Primer plato: " + primerPlato);
        System.out.println("Segundo plato: " + segundoPlato);
        System.out.println("Bebida: " + bebida);
        System.out.println("Total: $" + total);
        System.out.println();
    }

    // Método 3: Primer plato + segundo plato + bebida + postre
    public void calcularPedido(String primerPlato, double costoPrimerPlato,
                               String segundoPlato, double costoSegundoPlato,
                               String postre, double costoPostre,
                               String bebida, double costoBebida) {

        double total = costoPrimerPlato + costoSegundoPlato + costoPostre + costoBebida;

        System.out.println("Pedido 3");
        System.out.println("Primer plato: " + primerPlato);
        System.out.println("Segundo plato: " + segundoPlato);
        System.out.println("Postre: " + postre);
        System.out.println("Bebida: " + bebida);
        System.out.println("Total: $" + total);
        System.out.println();
    }

    public static void main(String[] args) {

        Pedido pedido1 = new Pedido();
        pedido1.calcularPedido("Sancocho", 5000, "Gaseosa", 2000);

        Pedido pedido2 = new Pedido();
        pedido2.calcularPedido("Crema de verduras", 5000,
                "Churrasco", 6000,
                "Gaseosa", 2000);

        Pedido pedido3 = new Pedido();
        pedido3.calcularPedido("Crema de espinacas", 5000,
                "Salmon", 10000,
                "Tiramisu", 5000,
                "Gaseosa", 2000);
    }
}