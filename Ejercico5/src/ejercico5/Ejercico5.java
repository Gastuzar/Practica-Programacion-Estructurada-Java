
package ejercico5;

import java.util.Scanner;


public class Ejercico5 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int sumaPares = 0;      
        int bandera = 0;
                
        while (bandera ==0) {            
            
            System.out.println("Ingrese un numero: (0 para terminar)");
            int num = sc.nextInt();
            
            
            if (num == 0) {  
                bandera++;
            }

            if (num % 2 == 0) {
                sumaPares += num;  
            }
        }

        System.out.println("La suma de los numeros pares es: " + sumaPares);
    }    
}
