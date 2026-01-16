package org.example;

import java.util.Scanner;

public class EjercicioWillian{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int valorSeleccionadoDinamico, diaSemana, esMiembro, esCombo;
        String menuSeleccionado = "", acompanamientoSeleccionado = "", bebidaSeleccionada = "", mensajeDescuento = "";
        double valorMenu = 0, valorAcompanamiento = 0, valorBebida = 0, descuento = 0, subtotal = 0, total = 0, granTotal = 0, descuentoMiembro = 0;
        boolean esHamburguesaClasica = false;



        try{

            System.out.println("¡Hola, Bienvenido a Java burger! \n");

            System.out.print("""
        Qué día de la semana es?:
        1. Lunes.
        2. Martes.
        3. Miércoles.
        4. Jueves.
        5. Viernes.
        6. Sábado.
        7. Domingo.
        Seleccione: """ + " ");
            diaSemana = input.nextInt();

            if(diaSemana < 1 || diaSemana > 7) {
                throw new RuntimeException("El número ingresado no es un día de la semana válida");
            }

            System.out.print("El cliente es miembro del programa de lealtad? (1.Sí / 2:No): ");
            esMiembro = input.nextInt();
            if(esMiembro < 1 || esMiembro > 2){
                throw new RuntimeException("El número ingresado no hace parte del programa de lealtad");
            }

            System.out.print("""
        Esta es nuestra carta:
        1. Hamburguesa Clásica ($8.50).
        2. Sándwich de Pollo ($7.75).
        3. Wrap Vegetariano ($7.00).
        Seleccione: """ + " ");
            valorSeleccionadoDinamico = input.nextInt();

            switch (valorSeleccionadoDinamico){
                case 1:
                    valorMenu = 8.50;
                    menuSeleccionado = "Hamburguesa Clásica ($8.50)";
                    esHamburguesaClasica = true;
                    break;
                case 2:
                    valorMenu = 7.75;
                    menuSeleccionado = "Sándwich de Pollo ($7.75)";
                    break;
                case 3:
                    valorMenu = 7.00;
                    menuSeleccionado = "Wrap Vegetariano ($7.00)";
                    break;
                default:
                    throw new RuntimeException("El número ingresado no hace parte de nuestra carta");

            }

            System.out.print("Desea el menú en combo? (1.Sí / 2:No): ");
            esCombo = input.nextInt();

            if (esCombo == 1) {

                System.out.print("""
          Acompañamiento:
          1. Papas Fritas: ($2.50).
          2. Aros de Cebolla: ($3.00).
          Seleccione: """ + " ");
                valorSeleccionadoDinamico = input.nextInt();
                switch (valorSeleccionadoDinamico){
                    case 1:
                        valorAcompanamiento = 2.50;
                        acompanamientoSeleccionado = "Papas Fritas ($2.50)";
                        break;
                    case 2:
                        valorAcompanamiento = 3.00;
                        acompanamientoSeleccionado = "Aros de Cebolla ($3.00)";
                        break;
                    default:
                        throw new RuntimeException("El número ingresado no hace parte de los acompañamientos");
                }

                System.out.print("""
          Bebida:
          1. Gaseosa: ($2.00).
          2. Agua: ($1.50).
          Seleccione: """ + " ");
                valorSeleccionadoDinamico = input.nextInt();

                switch (valorSeleccionadoDinamico){
                    case 1:
                        valorBebida = 2.00;
                        bebidaSeleccionada = "Gaseosa ($2.00)";
                        break;
                    case 2:
                        valorBebida = 1.50;
                        bebidaSeleccionada = "Agua ($1.50)";
                        break;
                    default:
                        throw new RuntimeException("El número ingresado no hace parte de los acompañamientos");
                }
            } else if (esCombo == 2) {
                System.out.println("El cliente no eligió combo");
            } else {
                throw new RuntimeException("Debe seleccionar entre sí y no si desea un combo");
            }

            if (esCombo == 1) {
                descuento = 2.00;

                if(diaSemana == 2 && esHamburguesaClasica) {
                    descuento = valorAcompanamiento;
                }
            }
            subtotal = valorMenu + valorAcompanamiento + valorBebida;
            total = subtotal - descuento;
            if ( esMiembro == 1) {
                descuentoMiembro = total * 0.10;
            }
            granTotal = total - descuentoMiembro;

            System.out.println("===============================");
            System.out.println("       Resumen                 ");
            System.out.println("===============================");

            System.out.println("Menú Seleccionado: " + menuSeleccionado);
            System.out.println("Pidió combo: " + ( esCombo == 1 ? "Sí" : "No"));
            if(esCombo == 1) {
                System.out.println("Acompañamiento: " + acompanamientoSeleccionado);
                System.out.println("Bebida: " + bebidaSeleccionada);
                mensajeDescuento = "Descuento del combo: -$";

                if(diaSemana == 2 && esHamburguesaClasica) {
                    mensajeDescuento = "Promo \"Martes Loco\": -$";
                }
                System.out.println(mensajeDescuento + descuento);
            }
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("Total: $" + total);

            if (esMiembro == 1) {
                System.out.println("Felicidades!!!. Como eres miembro del programa de lealtad tienes un 10% de descuento sobre toda la compra");
                System.out.println("Gran Total: $" + granTotal);
            }

        } catch (Exception e) {
            System.out.println("Ocurrió un error en la toma del pedido");
            System.out.println(e.getMessage());
        }
    }
}
