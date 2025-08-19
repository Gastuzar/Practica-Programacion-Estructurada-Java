

package ejercico10;

import java.util.Scanner;

public class Ejercico10 {
    
    public static int actualizarStock(int stockActual, int cantidadVendida,int cantidadRecibida){
        int nuevoStock = (stockActual - cantidadVendida) + cantidadRecibida;
        return nuevoStock;       
    }

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = sc.nextInt();
        
        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = sc.nextInt();
        
        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = sc.nextInt();
        
        int actualizarStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        System.out.println("El nuevo stock del producto es: "+actualizarStock);
    }
    
}
