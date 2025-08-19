package ejercico3;

import java.util.Scanner;

public class Ejercico3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        
        int numMayor = 0;
                
        if (edad >= 60 ) {
            System.out.println("Adulto mayor");
        } else if (edad >= 18 && edad <= 59) {
            System.out.println("Adulto");
        } else if (edad >= 12 && edad <= 17) {
            System.out.println("Adolescente");
        } else{
            System.out.println("Niño");
        }
    }
}