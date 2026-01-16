package org.example;

import java.util.Scanner;

public class Ejercicio_9 {
    public static void main(String[] args) {
        Scanner leer= new Scanner(System.in);
        int numero;
        System.out.println("Ingresa un número");
        numero=leer.nextInt();
        if (numero > 0){
            System.out.println("El numero es positivo");
        } else if (numero < 0) {
            System.out.println("El numero es negativo");
        }else {
            System.out.println("El numero es cero");

        }
    }
}
