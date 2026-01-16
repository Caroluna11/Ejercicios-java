import java.util.Scanner;

public class Menu_repetitivo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int menu=0;
        while (menu!=3){
            System.out.println("""
                    1. Saludar
                    2.Despedirse
                    3.Salir""");
            menu=sc.nextInt();
            switch (menu){
                case 1-> System.out.println("Hola");
                case 2 -> System.out.println("Adios");
                case 3 ->{
                    System.out.println("Salir");

                }
            }

        }
    }
}
