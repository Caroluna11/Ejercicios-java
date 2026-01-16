package Ejercicio_3.implementacion;

import java.util.Scanner;

import static Ejercicio_3.Metodo.Ejercicio_3.esMayorEdad;

public class implementacion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int edad = 0;
        System.out.println("Por favor ingresa tu edad");
        edad= sc.nextInt();
        esMayorEdad(edad);
    }
}
