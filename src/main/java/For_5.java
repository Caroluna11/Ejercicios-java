import java.util.Scanner;

public class For_5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int numero1, numero2, contador=0;
        System.out.println("Por favor ingresa un número ");
        numero1=sc.nextInt();
        System.out.println("Por favor ingresa un número ");
        numero2= sc.nextInt();

        for (int i = numero1; i <=numero2; i++) {
            if (i%2 !=0){
                System.out.println(i);
                contador++;
        }
        }
        System.out.println("Total de pares: " + contador);
    }
}
