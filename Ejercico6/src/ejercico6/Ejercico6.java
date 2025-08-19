
package ejercico6;

import java.util.Scanner;


public class Ejercico6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresar 10 numeros enteros");
        int contador = 1;
        int numPositivo = 0;
        int numNegativo =0;
        int Cero = 0;
        
        while (contador <= 10){
            System.out.println("Ingrese el numero "+contador+": ");
            int numIngresado = sc.nextInt();
            if (numIngresado > 0) {
                numPositivo++;
            } else if (numIngresado < 0){
                numNegativo++;
            } else{
                Cero++;
            }
            contador++;
        }
            System.out.println("Positivos: "+numPositivo+"\nNegativos: "+numNegativo+"\nCeros: "+Cero);
    }
}
