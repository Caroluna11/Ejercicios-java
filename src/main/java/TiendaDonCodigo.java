import java.util.Scanner;

public class TiendaDonCodigo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double [] ventas;
        int ventasDelDia,ventasMayoresPromedio=0;
        double totalVentas=0, promedioVentas, ventaAlta, ventaBaja;
        try {
            System.out.println("Por favor ingresa la cantidad de ventas del día de hoy");
            ventasDelDia=sc.nextInt();

            if (ventasDelDia<=0){
                System.out.println("No se realizaron ventas hoy 🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲");
                return;
            }
            ventas=new double[ventasDelDia];


            for (int i = 0; i < ventasDelDia; i++) {
                System.out.println("Por favor ingresa la venta #" + (i + 1));
                ventas[i] = sc.nextDouble();
            }
        } catch (Exception e) {
            System.out.println("Por favor ingresa un valor valido");
            return;
        }

            for (int i = 0; i < ventasDelDia; i++) {
                totalVentas += ventas[i];
            }

        promedioVentas=totalVentas/ventasDelDia;
        ventaAlta=0;
        ventaBaja=ventas[0];

        for (int i = 0; i <ventasDelDia ; i++) {
            if (ventas[i]>promedioVentas){
                ventasMayoresPromedio++;
            }
            if (ventas[i]>ventaAlta){
                ventaAlta=ventas[i];
            }
            if (ventas[i]< ventaBaja){
                ventaBaja=ventas[i];
            }
        }
        System.out.println("El total de ventas del día de hoy fue: " + totalVentas);
        System.out.println("El promedio de ventas de hoy es: " + promedioVentas);
        System.out.println("Ventas mayores al promedio: " + ventasMayoresPromedio);
        System.out.println("La venta más alta del día fue: " + ventaAlta );
        System.out.println("La venta más baja del día fue: " + ventaBaja );
    }
}
