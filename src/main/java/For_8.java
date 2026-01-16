import java.util.Scanner;

public class For_8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int calificacion1;
        int contadorAprobados=0, contadorNoaprobados=0;
        
        for (int i = 0; i <5; i++) {
            System.out.println("Por favor ingrese la calificación " + (i+1));
            calificacion1= sc.nextInt();

            if (calificacion1>=60){
                System.out.println("Aprobatoria");
                contadorAprobados++;
            }else {
                System.out.println("Reprobatoria");
                contadorNoaprobados++;
            }
        }
        System.out.println("Estudiantes aprobados: " + contadorAprobados);
        System.out.println("Estuadiantes no aprobados: " + contadorNoaprobados);
    }
}
