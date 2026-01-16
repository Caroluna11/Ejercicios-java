import java.util.Scanner;

public class Array_11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final int DIA_SEMANA=7;
        double [] gastos= new double[DIA_SEMANA];
        double gastosTotales=0;
        for (int i = 0; i < DIA_SEMANA; i++) {
            System.out.println("Ingresa los gastos del día " + (i+1));
            gastos[i]=sc.nextDouble();
        }
        for (int i = 0; i < DIA_SEMANA; i++) {
            gastosTotales+=gastos[i];
        }
        System.out.println("Los gastos de esta semana fueron: $" + gastosTotales);
    }
}
