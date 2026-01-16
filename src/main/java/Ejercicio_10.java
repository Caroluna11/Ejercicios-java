import java.util.Scanner;

public class Ejercicio_10 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        int edad;
        String menbresia;
        System.out.println("Bienvenido/a a nuestro club amantes de la noche para ingresar comfirma tu edad");
        edad= leer.nextInt();
        //leer.next()
        System.out.print("Ahora confirma si tienes membresia si/no");
        leer.nextLine();
        menbresia= leer.nextLine();

if (edad>=18) {
    if (menbresia.equals("si")) {
        System.out.println("Puedes ingresar al area VIP");
    } else {
        System.out.println("No puedes ingresar al area vip");
    }

    }
else{
    System.out.println("No puedes ingresar eres menor de edad");
}

            }
        }


