package org.example;

import java.util.Scanner;

public class Ejercicio_10 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
         String nombre;
        
        double nota_1,nota_2,nota_3;
        System.out.println("Por favor ingresa tu nombre");
        nombre= leer.nextLine();
        System.out.println("Ahora ingresa la nota 1");
        nota_1= leer.nextDouble();
        System.out.println("Ahora ingresa la nota 2");
        nota_2=leer.nextDouble();
        System.out.println("Ahora ingresa la nota 3");
        nota_3=leer.nextDouble();
       double promedio=(nota_1 + nota_2 + nota_3) /3;
       if (promedio >= 3.0){
           System.out.println("Felicitaciones tu promedio es de " + promedio + " aprobaste el curso");
       } else if ( promedio >= 2.0 ) {
            System.out.println("Lo sentimos debes habilitar la materia tu promedio es de " + promedio);
       } else {
           System.out.println("Lo sentimos debes repertir la asignatura tu promedio es " + promedio);
       }

    }
}
