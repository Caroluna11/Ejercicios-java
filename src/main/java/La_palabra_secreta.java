import java.util.Scanner;

public class La_palabra_secreta {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String secreta="Alma";
        String leer="";

        while (true){
            System.out.println("Adivina la plabra secreta");
            leer= sc.nextLine();
            if (leer.equalsIgnoreCase(secreta)){
                System.out.println("Felicitaciones encontraste la palabra secreta");
                break;
            }

        }
    }
}
