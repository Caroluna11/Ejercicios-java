package org.example;

import java.util.Scanner;

public class G1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        /*Bienvenida y Selección de Película
Al iniciar, el programa debe mostrar un mensaje de bienvenida.
Debe presentar una lista de tres películas en cartelera (películas: "Planeta Verde", "Soul", "Virtual Revolution") con su clasificación por edad ( "Para todos los públicos", "Mayores de 13 años", "Mayores de 18 años").
El sistema debe solicitar al usuario que elija una de las películas disponibles.
👤 2. Ingreso de Datos del Cliente
Una vez seleccionada la película, pedir al usuario que ingrese su edad.
Solicitar la cantidad de boletos que desea comprar.
⚙️ 3. Proceso de Validación y Cálculo
Verificar si la edad del cliente es apta para la película. Si no lo es, mostrar un mensaje claro y finalizar la operación.
El precio base por cada boleto es de $7.00.
🏷️ 4. Aplicación de Promociones
El sistema debe aplicar automáticamente los siguientes descuentos, según corresponda:

Descuento por Edad
30% de descuento para niños menores de 12 años y adultos mayores de 60 años.

Promoción de Miércoles
50% de descuento sobre el total de la compra. No es acumulable con el descuento por edad.

Descuento por Grupo
15% de descuento adicional sobre el total a pagar si la compra es de 5 o más boletos (se aplica después de otros descuentos).

🧾 5. Resumen de la Compra
Al finalizar, el programa debe mostrar en pantalla un resumen detallado que incluya:

Nombre de la película seleccionada.
Cantidad de boletos.
Costo total sin descuentos.
Los descuentos aplicados (si los hubo).
El precio final a pagar.*/
        String titulo="";
        int clasificacion=0;
        int pelicula, edad, cantidadBoletos;
        final double PRECIO_BOLETO=7.00;
        double descuentoPorEdad=0 ,subTotal,total,descuentoMier=0, descuentoGrupo=0;
        String mensajeDescuentos="";
        String respuestaMier;
        boolean miercoles=false;

        System.out.println("Bienvenido al cine de Aurelio 👽👽👽");
        System.out.println("En este momento tenemos 3 peliculas disponibles: ");
        System.out.println(" 1 Planeta verde (Para todo público ) ");
        System.out.println(" 2 Soul (apta para mayores de 13 años)");
        System.out.println(" 3 Virtual Revolution (apta para mayores de 18 años");
        System.out.println("Para continuar elige una de las 3 peliculas que tenemos en cartelera actualmente (1,2 ó 3)");
        pelicula= sc.nextInt();
        switch (pelicula){
            case 1 -> {
                titulo="Planeta Verde";
                clasificacion=0;
            }
            case 2 ->{
                titulo= "Soul";
                clasificacion= 13;
            }
            case 3 ->{
                titulo="Virtual Revolution";
                clasificacion=18;
            }default -> {
                System.out.println("Por favor ingresa un número valido (1,2,3)");
                return;
            }


        }
        System.out.println("Elegiste ver: " + titulo);
        System.out.println("Por favor verifica tu edad");
        edad= sc.nextInt();
        if (edad >= clasificacion){
            System.out.println("Tienes la edad para ver la pelicula " + titulo);
        } else {
            System.out.println("Lo sentimos no tienes la edad suficiente para ver la pelicula: " + titulo);
            return;
        }
        System.out.println("Ahora ingresa la cantidad de boletos que deseas comprar, cada boleto tiene un valor de $7.00");
        cantidadBoletos= sc.nextInt();
        sc.nextLine();
        System.out.println("¿Hoy es Miercoles? (Si/No)");
        respuestaMier=sc.nextLine();
        subTotal=cantidadBoletos* PRECIO_BOLETO;

        if (respuestaMier.equalsIgnoreCase("si")){
            descuentoMier=0.50;
            mensajeDescuentos+="Tienes un descuento del 50% por ser Miercoles \n";
            miercoles=true;
        }

        if ((edad <12 || edad>60 ) && !miercoles){
            descuentoPorEdad=0.30;
            mensajeDescuentos+= "Tienes un descuento del 30% en tu boleto \n";
        }
        if (cantidadBoletos>=5){
            descuentoGrupo=0.15;
            mensajeDescuentos+="Tienes un descuento del 15% por comprar más de 5 boletos \n";
        }else {
            System.out.println("No tienes descuento por pobre");
        }
        total=subTotal-subTotal*descuentoMier-subTotal*descuentoPorEdad-subTotal*descuentoGrupo;
        System.out.println("Detalle de la factura 👽👽👽👽👽👽👽👽👽👽");
        System.out.println("Elegiste ver: " + titulo);
        System.out.println("Compraste: " + cantidadBoletos + " boletos");
        System.out.println("Tu subtotal es de:" + subTotal );
        System.out.print(mensajeDescuentos);
        System.out.println("El total de tu compra es: " + total);
    }
}
