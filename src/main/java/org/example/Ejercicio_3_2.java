package org.example;

import java.util.Scanner;

public class Ejercicio_3_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int opcion;
        System.out.println("Bienvenido para continuar seleccione una de nuestras opciones" + " " +
                " 1)Guardar" +
                " 2)Abrir" +
                " 3)Revisar" +
                " 4)Salir");
        opcion= sc.nextInt();
        switch (opcion){
            case 1:
                System.out.println("Elegiste la opción de guardar");
                break;
            case 2:
                System.out.println("Elegiste de la opción de Abrir");
                break;
            case 3:
                System.out.println("Elegiste la opción de revisar");
                break;
            case 4:
                System.out.println("Elegiste la opción de salir");
                break;

        }
    }
}
