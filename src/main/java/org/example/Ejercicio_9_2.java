package org.example;

import java.util.Scanner;

public class Ejercicio_9_2 {
    public static void main(String[] args) {
        Scanner leer= new Scanner(System.in);
        double lado1,lado2, lado3;
        System.out.println("Por favor ingresa el primer lado de un triangulo");
        lado1= leer.nextDouble();
        System.out.println("Por favor ingresa el segundo lado de un triangulo");
        lado2= leer.nextDouble();
        System.out.println("Por favor ingresa el tercer lado de un triangulo");
        lado3= leer.nextDouble();
        if (lado1 == lado2 && lado2== lado3) {
            System.out.println("El triangulo es Equilátero");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2== lado3) {
            System.out.println("El triangulo es Isóseles");
        } else {
            System.out.println("El triangulo es un escaleno");

        }

    }
}
