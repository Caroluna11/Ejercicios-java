package org.example;

import java.util.Scanner;

public class Evalucion_G1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad, cantidad, clasificacion;
        String titulo;
        boolean miercoles;
        int pelicula = 0;
        double descuento = 0;
        double descuentogrupo;
        double valor = 7.00;
        System.out.println("Bienvenido al cinema CINE-GEMA");
        System.out.println("En este momento tenemos en cartelera las siguientes 3 peliculas");
        System.out.println("1 Planeta verde (Para mayores de 13 años");
        System.out.println("2 Soul (Para todo publico)");
        System.out.println("3 Virtual Revolution (Solo para mayores de 18 años)");
        System.out.println("Ahora por favor ingrese el número de pelicula de la cual este interesado/a en comprar el boleto");
        pelicula = sc.nextInt();

        switch (pelicula) {
            case 1 -> {
                clasificacion = 13;
                titulo = "Planeta verde";
            }
            case 2 -> {
                clasificacion = 0;
                titulo = "Soul";
            }
            case 3 -> {
                clasificacion = 18;
                titulo = "Virtual Revolution";
            }
            default -> {
                System.out.println("Por favor ingrese un valor valido");
                return;
            }
        }

        System.out.println("Ahora por favor ingrese su edad");
        edad = sc.nextInt();
        if (edad < clasificacion) {
            System.out.println("Lo sentimos no cumples con la edad minima para ver: " + titulo);
            return;
        }
        System.out.println("Selecciona la cantidad de boletas que deseas adquirir, cada una tiene un valor de $7.00");
        cantidad = sc.nextInt();
        System.out.println("Hoy es Miercoles True/False");
        sc.nextLine();
        miercoles = sc.nextBoolean();
        if (miercoles) {
            descuento = valor * 0.5;
            System.out.println("Tienes un 50% de descuento por ser Miercoles " + descuento);
        } else if (edad < 12 || edad > 60) {
            descuento = valor * 0.3;
            System.out.println("Tienes derecho a un 30% de descuento " + descuento);
        }
        if (cantidad>5){
            descuentogrupo=(valor-descuento)*0.15;
            System.out.println("Tienes un descuento adicional por el grupo " + descuentogrupo);

        }


    }





        }



