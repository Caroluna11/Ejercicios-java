package org.example;

import java.util.Scanner;

public class JavaBurguer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final double HAMBURGUESA=8.50,SANDWINCH=7.75,WRAP=7.00;
        final double PAPAS=2.50, AROS=3.00,GASEOSA=2.00,AGUA=1.50;
        String respuestaAcompanamiento,respuestaMartes,lealtad;
        int eleccionMenu,menuAcompanamientos,menuBebidas;
        double descuentoMartes=0,descuentoFiel=0,descuentoCombo=0;
        double platoPrincipal=0,Acompanamiento=0,bebida=0;
        boolean esMartes=false;
        String productos="";
        double total,subtotal;
        try {
            System.out.println("Bienvenido a Java-Burguer 🍔🍔🍔🍔🍔🍔🍔");
            System.out.println("El menú de nuestro restaurante es: ");
            System.out.println(" 1 Hamburguesa clasica: " + HAMBURGUESA);
            System.out.println(" 2 Sandwich de pollo: " + SANDWINCH);
            System.out.println(" 3 Wrap vegetariano: " + WRAP );
            System.out.println("Por favor escoge una de las tres opciónes (1,2,3)");
            eleccionMenu=sc.nextInt();
            sc.nextLine();


            switch (eleccionMenu){
                case 1 -> {
                    System.out.println("Escogiste Hamburguesa clasica");
                    platoPrincipal=HAMBURGUESA;
                    productos+="Hamburguesa Clasica \n";
                }
                case 2 -> {
                    System.out.println("Escogiste Sandwich de pollo");
                    platoPrincipal=SANDWINCH;
                    productos+=" Sandwich de pollo \n ";
                }

                case 3 -> {
                    System.out.println("Escogiste Wrap vegetariano");
                    platoPrincipal=WRAP;
                    productos+=" Wrap vegetariano \n ";
                }
                default -> {
                    System.out.println("Selecciona una opcion valida (1,2 ó 3)");
                    return;
                }
            }

        } catch (Exception e) {
            System.out.println("Ocurrio un error ");
        }

        System.out.println("Deseas agregar un acompañamiento para tú menú? Si/No");
        respuestaAcompanamiento= sc.nextLine();
        if (respuestaAcompanamiento.equalsIgnoreCase("Si")){
            System.out.println("Menú de acompañamientos");
            System.out.println(" 1 Papas a la francesa: " + PAPAS);
            System.out.println(" 2 Aros de cebolla: " + AROS);
            System.out.println("Por favor selecciona una de las opciones (1 ó 2)");
            menuAcompanamientos= sc.nextInt();
            sc.nextLine();

            switch (menuAcompanamientos){
                case 1 -> {
                        System.out.println("Escogiste papas a la francesa");
                        Acompanamiento=PAPAS;
                    productos+="Papas a la francesa \n";
                }
                case 2 ->{
                        System.out.println("Escogiste aros de cebolla");
                        Acompanamiento=AROS;
                    productos+="Aros de cebolla \n";
                }
                default -> {
                    System.out.println("Por favor ingresa una opción valida (1 ó 2)");
                    return;
                }
            }

        } else if (respuestaAcompanamiento.equalsIgnoreCase("NO")) {
            System.out.println(" No agregaremos un acompañamiento a tu pedido");
        } else {
            System.out.println(" No elegiste una opción valida");
            return;
        }
        System.out.println("Bebidas");
        System.out.println(" 1 Gaseosa de cola: " + GASEOSA);
        System.out.println(" 2 Agua más fria que el corazón de tu ex: " + AGUA);
        System.out.println(" 3 No deseas agregar bebida a tu orden");
        System.out.println("Por favor selcciona una de las 3 opciónes (1,2 ó 3)");
        menuBebidas= sc.nextInt();
        sc.nextLine();
        switch (menuBebidas){
            case 1 -> {
                    System.out.println("Elegiste gaseosa: " + GASEOSA);
                    bebida=AGUA;
                productos+="Gaseosa \n";
            }
            case 2 -> {
                System.out.println("Elegiste agua muy, muy fría: " + AGUA);
                bebida=AGUA;
                productos+="Wiwita \n";
            }
            case 3 -> System.out.println("Elegiste atragantarte");
            default -> {
                System.out.println("No elegiste alguna de las opciones validas ");
                return;
            }


        }
        subtotal=platoPrincipal + Acompanamiento + bebida;

        System.out.println("¿Que día de la semana es?");
        respuestaMartes= sc.nextLine();
        if (respuestaMartes.equalsIgnoreCase("martes") && respuestaAcompanamiento.equalsIgnoreCase("si")){
            System.out.println("Tu acompañamiento será gratis por ser martes ");
            Acompanamiento=0;
            esMartes=true;
        }


        if((platoPrincipal !=0 && Acompanamiento !=0 && bebida !=0) && !esMartes){
            descuentoCombo=2.00;
            System.out.println("Tienes un descuento de: " + descuentoCombo);
        }
        System.out.println("Hace parte del programa de lealtad Si/No");
        lealtad= sc.nextLine();
        if (lealtad.equalsIgnoreCase("si")){
            descuentoFiel=0.10;
            System.out.println("Tienes un descuento del 10% por ser parte de nuestros clientes fieles");
        }

        total= subtotal-subtotal*descuentoMartes-subtotal*descuentoFiel-descuentoCombo;

        System.out.println("Resumen de factura 🍔");
        System.out.println("Elegiste llevar:");
        System.out.println(productos);
        System.out.println("Tu subtotal es de: " + subtotal);
        System.out.println("Tu total es de:" + total);


        }

    }



