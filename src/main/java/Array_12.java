import java.util.Scanner;

public class Array_12 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        final int CANTIDAD_NOTAS=8;
        int [] calificaciones= new int[CANTIDAD_NOTAS];
        int numeroMenor=0;

        for (int i = 0; i < CANTIDAD_NOTAS ; i++) {
            System.out.println("Ingresa la nota #"+ (i+1) + " debe ser un número entre 0 y 100 " );
            calificaciones[i] = sc.nextInt();
            if (calificaciones[i] < 0 || calificaciones[i] > 100) {
                System.out.println("Ingresa un valor valido");
                return;
            }
        }
        numeroMenor=calificaciones[0];
        for (int i = 0; i < CANTIDAD_NOTAS; i++) {
                if (calificaciones[i] < numeroMenor) {
                    numeroMenor = calificaciones[i];
                }
        }
        System.out.println("La calificacion con menor valor es: " + numeroMenor);
    }
}
