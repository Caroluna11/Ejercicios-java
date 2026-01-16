import java.util.Scanner;

public class Array_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ventaPopular= 0;
        int posicion= 0;
        int cantidadProductos= 0;
        try {

            System.out.println("Ingresa cantidad de productos: ");
            cantidadProductos = sc.nextInt();
            sc.nextLine();
            if (cantidadProductos<=0){
                System.out.println("No tienes productos el día de hoy :C");
                return;
            }
        }catch (RuntimeException e){
            System.out.println("Valor invalido");
        }

        String[] productos = new String[cantidadProductos];
        int[] ventas = new int[cantidadProductos];

        try {
            for (int i = 0; i < productos.length; i++) {
                System.out.println("Ingrese el nombre del producto #" + (i+1));
                productos[i] = sc.nextLine();
                System.out.println("Ingrese las ventas del producto \"" + productos[i]+"\"");
                ventas[i] = sc.nextInt();
                sc.nextLine();
            }
        }catch (RuntimeException e){
            System.out.println("Valor invalido");
        }


        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] > ventaPopular){
                ventaPopular = ventas[i];
                posicion = i;
            }
        }
        System.out.println("El producto mas vendido es \"" + productos[posicion] + "\" con un numero de ventas " + ventas[posicion]);
    }
}