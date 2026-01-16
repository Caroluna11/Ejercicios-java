package org.example;

import java.util.Scanner;

public class Ejercicio_20 {
    public static void main(String[] args) {
        Scanner leer= new Scanner(System.in);
        double examen1,examen2,examen3,promedio;

        System.out.println("Ingrese la nota 1");
        examen1= leer.nextDouble();
        System.out.println("Ingrese la nota 2");
        examen2 = leer.nextDouble();
        System.out.println("Ingrese la nota 3");
        examen3 = leer.nextDouble();
        promedio=(examen1 + examen2 + examen3)/3;

        System.out.println("La nota promedio es " + promedio);

    }
}
