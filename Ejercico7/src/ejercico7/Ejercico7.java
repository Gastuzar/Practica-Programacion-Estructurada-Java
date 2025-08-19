
package ejercico7;

import java.util.Scanner;


public class Ejercico7 {


    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        int bandera = 0;
        do {                
            System.out.print("Ingrese una nota (0-10): ");
            int nota = sc.nextInt();
            if (nota > 0 && nota < 10) {
                int notaGuardada = nota;
                System.out.println("Nota guardada correctamente: "+notaGuardada);
                bandera++;
            } else {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");        
            }
        } while(bandera == 0);
    }
}

