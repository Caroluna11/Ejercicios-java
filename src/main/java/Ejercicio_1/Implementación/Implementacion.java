package Ejercicio_1.Implementación;

import java.util.Scanner;

import static Ejercicio_1.Metodos.Metodos.saludar;

public class Implementacion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String nombre="";
        System.out.println("Por favor ingresa tu nombre");
        nombre=sc.nextLine();
        saludar (nombre);

    }
}
