import java.util.Scanner;

public class Array_8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int cantidadNotas=0;
        System.out.println("Por favor ingresa la cantidad de notas");
        cantidadNotas= sc.nextInt();
        double[] calificacion = new double[cantidadNotas];
        double promedio=0;
        for (int i = 0; i < calificacion.length ; i++) {
            System.out.println("Por favor ingresa la nota # " + (i+1));
            calificacion[i]= sc.nextDouble();
        }
        for (int i = 0; i < calificacion.length; i++) {
            promedio+=calificacion[i];
        }
        promedio=promedio/ calificacion.length;
        System.out.println("Tu promedio es:" + promedio);
    }
}
