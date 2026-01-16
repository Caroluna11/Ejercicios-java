package org.example;

import java.util.Scanner;

public class Ejercicio_5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int mes , anio;
        System.out.println("Por favor ingresa el número de mes que necesitas (números validos 1-12)");
        mes= sc.nextInt();
        System.out.println("Por favor ingresa el año");
        anio= sc.nextInt();
        switch (mes){
            case 1->
                System.out.println("Escogiste el mes de Enero, el cual tiene 31 días");
            case 2 -> {

                if (anio%4==0 && anio>1582){
                    System.out.println("En este caso el año es bisiesto así que Febrero tiene 29 días");
                }else {
                    System.out.println("Escogiste el mes de Febrero, el cual tiene 28 días ");
                }
            }

            case 3->
                System.out.println("Escogiste el mes de Marzo, el cual tiene 31 días");
            case 4->
                System.out.println("Escogiste el mes de Abril, el cual tiene 30 días");
            case 5->
                System.out.println("Escogiste el mes Mayo, el cual tiene 31 días ");
            case 6->
                System.out.println("Escogiste el mes Junio, este mes tiene 30 ");
            case 7->
                System.out.println("Escogiste el mes de Julio, el cual tiene 31 días");
            case 8->
                System.out.println("Escogiste el mes de Agosto, el cual tiene 31 días ");
            case 9->
                System.out.println("Escogiste el mes de Septiembre, el cual tiene 30 días ");
            case 10->
                System.out.println("Escogiste el mes Octubre, el cual tiene 31 días");
            case 11->
                System.out.println("Escogiste el mes de Noviembre el cual tiene 30 días  ");
            case 12 ->
                System.out.println("Escogiste Diciembre, el cual tiene 31 días ");


        }
    }
}
