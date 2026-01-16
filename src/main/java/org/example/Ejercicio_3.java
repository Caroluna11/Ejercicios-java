package org.example;

import java.util.Scanner;

public class Ejercicio_3 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        int numero1,numero2;
        System.out.println("Ingresa el primer número");
        numero1= leer.nextInt();
        System.out.println("Ingresa el segundo número");
        numero2= leer.nextInt();
        if (numero1 > numero2){
            System.out.println("El " + numero1 + " Es mayor que " + numero2);
        } else if (numero1==numero2) {
            System.out.println("El numero  " + numero1 + " es igual al numero  " + numero2);
        } else {
            System.out.println("El numero  " + numero2 + " es mayor que el numero  " + numero1);
        }



    }
}
