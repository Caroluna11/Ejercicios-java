package org.example;

import java.util.Scanner;

public class Ejercicio4_1 {
    public static void main(String[] args) {
        Scanner leer= new Scanner(System.in);
        String estudianteTiempoCompleto, recomendado;
        double promedio;
        System.out.println("Bienvenido a nuestro programa de prestamos");
        System.out.println("Por favor indicanos si en este momento eres estudiante de tiempo completo");
        estudianteTiempoCompleto= leer.nextLine();
        System.out.println("Ahora por favor ingresa tu promedio");
        promedio= leer.nextDouble();
        leer.nextLine();
        System.out.println("Para finalizar por favor indiquenos si en este momento se encuentra recomendado por un profesor");
        recomendado= leer.nextLine().toUpperCase();
        if ((estudianteTiempoCompleto.equalsIgnoreCase("sí")&& promedio>=3.0) || recomendado.equalsIgnoreCase("Sí")){
            System.out.println("Eres elegible para nuestro prestamo");

        }else
            System.out.println("En este momento no eres elegible para nuestro prestamo");
    }
}
