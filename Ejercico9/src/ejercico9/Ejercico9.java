
package ejercico9;

import java.util.Scanner;


public class Ejercico9 {
    
    public static double calcularCostoEnvio(double peso,String zona){
        double costoEnvio;
        if (zona.equalsIgnoreCase("Nacional")) {
            costoEnvio = peso * 5;
        } else {
            costoEnvio = peso * 10;
        }
        return costoEnvio;
        
   }
    public static double calcularTotalCompra(double precio, double costoEnvio){
        double precioFinal = precio + costoEnvio;
        return precioFinal;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();
        
        System.out.print("Ingrese el peso del producto: ");
        double peso = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = sc.nextLine();
        
        double costoEnvio = calcularCostoEnvio(peso, zona);
        double precioFinal = calcularTotalCompra(precio, costoEnvio);
        
        System.out.println("El costo de envío es: "+costoEnvio+"\nEl total a pagar es: "+precioFinal);     
    }
    
}

