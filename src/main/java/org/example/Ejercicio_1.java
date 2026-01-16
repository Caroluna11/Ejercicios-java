package org.example;

import java.util.Scanner;

public class Ejercicio_1 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double numero1, numero2;
        char operacion;


        try {
            System.out.println("Bienvenido a nuestra calculadora");
            System.out.println("Para comenzar ingresa el primer número");
            numero1 = leer.nextDouble();
            System.out.println("Ahora ingresa el segundo número");
            numero2 = leer.nextDouble();
            System.out.println("Para finalizar ingrese la operacion que desea realizar (+,-,*,/)");
            operacion = leer.next().charAt(0);
            switch (operacion) {
                case '+':
                    System.out.println("El resultado es " + (numero1 + numero2));
                    break;
                case '-':
                    System.out.println("El resultado es " + (numero1 - numero2));
                    break;
                case '*':
                    System.out.println("El resultado es " + numero1 * numero2);
                    break;
                case '/':
                    System.out.println("El resultado de la operación es " + numero1 / numero2);
                    break;
            }

        } catch (Exception e) {
            System.out.println("Ingresa un valor valido");
        }
    }
}
