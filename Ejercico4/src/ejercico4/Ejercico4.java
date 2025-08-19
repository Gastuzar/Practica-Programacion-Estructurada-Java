package ejercico4;

import java.util.Scanner;


public class Ejercico4 {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();
        sc.nextLine();
        
        System.out.println("Descuentos: \nCategoría A: 10% de descuento\nCategoría B: 15% de descuento\nCategoría C: 20% de descuento\n");
        
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String descuento = sc.nextLine();
        
        double precioFinal;
        
        if (descuento.equalsIgnoreCase("a")) {
            precioFinal = precio - (precio * 10.0 / 100);
            System.out.println("Descuento aplicado: 10%\nPrecio final: " + precioFinal);
            
        } else if (descuento.equalsIgnoreCase("b")) {
            precioFinal = precio - (precio * 15.0 / 100);
            System.out.println("Descuento aplicado: 15%\nPrecio final: " + precioFinal);
            
        } else if (descuento.equalsIgnoreCase("c")) {
            precioFinal = precio - (precio * 20.0 / 100);
            System.out.println("Descuento aplicado: 20%\nPrecio final: " + precioFinal);
            
        } else {
            System.out.println("Categoría inválida, no se aplicó descuento.");
            precioFinal = precio;
        }
    }
    
}
