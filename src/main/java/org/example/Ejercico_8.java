package org.example;

import java.util.Scanner;

public class Ejercico_8 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        String contraseña;
        System.out.println("Por favor ingrese una contraseña para verificar su seguridad ");
        contraseña= leer.nextLine();
        boolean tieneLonguitud=contraseña.length()>=8;
        boolean tieneNumero= contraseña.matches(".*\\d.*");
        boolean sinEspacios= !contraseña.contains("  ");
        if (sinEspacios && tieneLonguitud && tieneNumero){
            System.out.println("Contraseña segura");
        } else
            System.out.println("La contraseña no es segura ");

    }
}
