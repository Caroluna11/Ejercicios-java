import java.util.Scanner;

public class Ejercicio_13 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        int antiguedad,desempeno,salario_bonificación;
        double salario,bonificacion;
        System.out.println("Para comenzar ingresa tu salario mensual");
        salario= leer.nextDouble();
        System.out.println("ahora ingresa la cantidad de años laborados");
        antiguedad= leer.nextInt();
        System.out.println("Para finalizar ingresa el desempeño de tu evaluación");
        desempeno= leer.nextInt();
        if (antiguedad>=5){
            if (desempeno >=4){
                bonificacion=salario*0.2;
              double  salrio_bonificación=salario+bonificacion;
                System.out.println("Tú bonificación es de "+ bonificacion + " ndy en total la bonificación con tu salario es: " + salrio_bonificación);
            }
        }
        else if (desempeno ==3 ){
            bonificacion=salario*0.15;
            System.out.println("Tienes " + bonificacion + " por tu desempeño");
        } else if (desempeno == 1 || desempeno==2 ) {
            bonificacion= salario*0.1;
            System.out.println("Tienes" + bonificacion + " por tu desempeño");
        }
        else {
            if (desempeno >=4){
                bonificacion=salario*0.1;
                System.out.println("Tienes " + bonificacion + " por tu desempeño");
                
            }else {
                bonificacion=salario*0.05;
                System.out.println("Tienes" + bonificacion + " por tu desempeño");
        }
        }

    }



}
