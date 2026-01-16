package org.example;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        String producto;
        double precioUnitario, cantidadUnidades, subTotal, descuento, impuestos, total, costoSubtotal;
        System.out.println("Bienvenido al supermercado de Luna");
        System.out.println("Para continuar ingrese por favor el nombre del producto");
        producto= leer.nextLine();
        System.out.println("Ahora ingresa el valor del producto");
        precioUnitario= leer.nextDouble();
        System.out.println("Ahora ingrese la candidad de "+ producto + " que desea llevar ");
        cantidadUnidades= leer.nextDouble();
        System.out.println("Llevas " + cantidadUnidades + " " + producto);
        subTotal= precioUnitario*cantidadUnidades;
        System.out.println("El subtotal de tu compra es " + subTotal );
        descuento= subTotal*0.15;
        System.out.println("El  descuento de tu compra es " + descuento);
        impuestos= subTotal*0.19;
        System.out.println("Los impuestos de tu compra son " + impuestos);
        costoSubtotal= subTotal+impuestos;
        total= costoSubtotal-descuento;
        System.out.println("El valor de tu compra es " + total);


        }

    }

