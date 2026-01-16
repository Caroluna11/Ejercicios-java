package org.example;

import java.util.Scanner;

public class Clase_8 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        boolean NuevoCliente;
        double MontoCompra;
        double valorDescuento, valorCondescuento;
        System.out.println("Bienvenido a nuestras tienda de consumibles");
        System.out.println("Para comenzar por favor indiquenos si es un nuevo cliente escribiendo True si es así o False en caso que no");
        NuevoCliente= leer.nextBoolean();
        System.out.println("Ahora por favor indiquenos el valor de su compra");
        MontoCompra= leer.nextInt();
        if ((MontoCompra>=100) || NuevoCliente){
            valorDescuento=MontoCompra*0.15;
            valorCondescuento= MontoCompra-valorDescuento;

            System.out.println("Tienes un 15% de descuento en tu compra el valor total es " + valorCondescuento);


        }
        else {
            System.out.println("En este momento no calificas para el descuento");
        }
    }
}
