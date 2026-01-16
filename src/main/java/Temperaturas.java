import java.util.Scanner;

public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double[] temperatura=new double[7];
        int incrementador=0;
        String continuar="n";
        String leer="";
        double maxima=0;
        double minima=0;
        while (incrementador< temperatura.length){
            System.out.println("Por favor ingresa la temperatura del día de hoy");
            temperatura[incrementador]=sc.nextDouble();
            sc.nextLine();
            incrementador++;
            System.out.println("Deseas ingresar otra temperatura? (s/n)");
            leer= sc.nextLine();
            if (leer.equalsIgnoreCase(continuar)){
                System.out.println("No deseas ingresar otra temperatura");
                break;
            }
        }
        System.out.println("Las temperaturas registradas fueron");
        for (int i = 0; i < incrementador; i++) {
            System.out.println(temperatura[i] + "°C");
        }
        if (incrementador>0){
            maxima=temperatura[0];
            minima=temperatura[0];
            for (int i = 1; i < incrementador; i++) {
                if (temperatura[i]>maxima) maxima=temperatura[i];
                if (temperatura[i]<minima)minima=temperatura[i];
            }
        }
        System.out.println("La temperatura más alta fue: " + maxima);
        System.out.println("La temperatura más baja fue: " + minima);
    }
}
