package org.example;

import java.util.Scanner;

public class Ejercicio_16 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        int cantidadPersonas;
        boolean mesasDisponibles;
        mesasDisponibles=true;
        System.out.println("Bienvenido al restaurante compre dos lleve 3");
        System.out.println("Por favor ingrese el número de personas para hacer la reservación");
        cantidadPersonas= leer.nextInt();
        leer.nextLine();
        System.out.println("Ahora confirma si tenemos mesas disponibles");
        mesasDisponibles= leer.nextBoolean();
        if (cantidadPersonas<8 && mesasDisponibles){
            System.out.println("Su reserva esta confirmada");
        }else {
            System.out.println("Lo sentimos por el momento no podemos realizar tu reserva");
        }

    }
}
