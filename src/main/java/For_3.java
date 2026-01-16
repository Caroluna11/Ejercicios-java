import java.util.Scanner;

public class For_3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int numero;
        System.out.println("Por favor ingresa un número del 1 al 10 ");
        numero= sc.nextInt();
        if (numero>=11){
            System.out.println("Por favor solo ingresa un número entre 1 a 10");
            return;
        }
        for (int i = 1; i <=10; i++) {
            System.out.println(numero + "*" + i + "=" + (numero*i));

        }
    }
}
