
package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese el primer numero: ");
        int num1 = sc.nextInt();
        
        System.out.print("Ingrese el segundo numero: ");
        int num2 = sc.nextInt();
        
        System.out.print("Ingrese el tercer numero: ");
        int num3 = sc.nextInt();
        
        int numMayor = 0;
                
        if (num1 > num2 && num1 > num3 ) {
            numMayor = num1;
        } else if (num2 > num3) {
            numMayor = num2;
        } else{
            numMayor = num3;
        }
     System.out.println("El numero mayor es: " + numMayor); 
      
    }
    
}
