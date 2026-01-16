import java.util.Scanner;

public class Suma_infinita {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int numero=0;
        int contadora=0;
        while (true){
            System.out.println("Ingresa un número entero");
            numero= sc.nextInt();
            contadora+=numero;

            if (numero==0){
                break;
            }
        }
        System.out.println("la suma de los números " + contadora);
    }
}
