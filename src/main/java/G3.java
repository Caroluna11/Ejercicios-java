import java.util.Scanner;

public class G3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double pesoPaquete=0.0,tarifa=0.0,cargoAdiccional=0,costoPorServicio=0,cargoFragil=0,descuentoMartes;
        int zonaDestino, express, respuestaFragil,respuestaMartes;
        String zona="", tipoServicio="";
        boolean martes=false;


        System.out.println("Bienvenido a rapidEnvío");
        System.out.println("Para continuar por favor ingresa el peso del paquete en Kilogramos");
        pesoPaquete= sc.nextDouble();
        if (pesoPaquete>50){
            System.out.println("Lo sentimos tu paquete supera los 50kg en este caso no podremos llevar tu paquete");
            return;
        }
        System.out.println("En este momento tenemos estas ciudades para llevar tu paquete");
        System.out.println(" 1 Zona A: local (misma ciudad");
        System.out.println(" 2 Zona B: Regional (departamentos cercanos)");
        System.out.println(" 3 Zona C: Nacional (Resto del pais) ");
        System.out.println(" 4 Zona D: Internacional ");
        System.out.println("Por favor ingresa el destino de tu paquete (1,2,3,4)");
        zonaDestino= sc.nextInt();
        switch (zonaDestino){
            case 1 -> {
               zona="Local";
               tarifa=5.0;
                System.out.println("Elegiste: " + zona + "por una tarifa de:" + tarifa);
            }
            case 2 -> {
                zona="Regional";
                tarifa=10;
                System.out.println("Elegiste: " + zona + "por una tarifa de:" + tarifa);
            }
            case 3-> {
                zona="Nacional";
                tarifa=15;
                System.out.println("Elegiste: " + zona + "por una tarifa de:" + tarifa);
            }
            case 4 -> {
                zona="Internacional";
                tarifa=30;
                System.out.println("Elegiste: " + zona + "por una tarifa de:" + tarifa);
            }
            default -> {
                System.out.println("Opción invalida");
                return;
            }
        }
        if (pesoPaquete <2){
            System.out.println("No tienes cargo adiccional por el peso del paquete");
            cargoAdiccional=0;
        } else if (pesoPaquete==2 || pesoPaquete <=10) {
            cargoAdiccional=tarifa*0.30;
            System.out.println("Tienes un cargo adiccional por el peso de tu paquete");
        } else if (pesoPaquete >10 ) {
            cargoAdiccional=tarifa*0.50;
            System.out.println("Tienes un cargo adiccional por el peso de tu paquete");
        }
        System.out.println("Tipos se servicios");
        System.out.println("1 Servicio estandar");
        System.out.println("2 Servicio express (aumenta la tarifa en un 40%");
        express= sc.nextInt();
        switch (express){
            case 1 -> {
                tipoServicio="Servicio Estandar";
                costoPorServicio=0;
            }
            case 2 -> {
                tipoServicio="Express";
                costoPorServicio=tarifa*0.40;
            }
            default -> {
                System.out.println("Opción no valida");
                return;
            }

        }
        System.out.println("El paquete es fragil? responda con 1 para si con cualquier número para No");
        respuestaFragil=sc.nextInt();
        if (respuestaFragil==1);{
            cargoFragil=tarifa*0.40;
            System.out.println("Tu tarifa tendrá un incremento del 40% por la fragilidad del paquete");
        }
        System.out.println("¿Es martes? responda 1 para si o cualquier número para no");
        respuestaMartes= sc.nextInt();

        if ((respuestaMartes==1) && zonaDestino==3) {
            martes=true;
            descuentoMartes=tarifa*0.20;
            System.out.println("Tienes un descuento del 20% por ser martes y hacer un envío nacional");
        }
        System.out.println("Resumen de la compra 👽👽👽");
        System.out.println("Elegiste enviar a la zona:" + zona + "tu paquete tiene un peso de:" + pesoPaquete);
        System.out.println("Tu costo base fue de:" + tarifa);
        System.out.println("Costos adiccionales: peso " + cargoAdiccional + "Servicio express" + express + "paquete fragil" + cargoFragil);

        }
    }

