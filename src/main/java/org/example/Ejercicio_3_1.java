package org.example;

import java.util.Scanner;

public class Ejercicio_3_1 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        boolean estaBloqueado;
        System.out.println("Para continuar confirma si estas bloqueado actualmente responde true en caso de que sea afirmativo  o false en caso de que sea negativo");
        estaBloqueado= leer.nextBoolean();

        if (!estaBloqueado){
            System.out.println("Acceso concedido");
        }else {
            System.out.println("Acceso denegado");
        }

    }
}
