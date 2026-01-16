public class Array_9 {
    public static void main(String[] args) {
       int[] numeros={10,20,5,7,13,15,45,23,18,666};
       int pares=0;
       for (int i = 0; i < numeros.length ; i++) {
            if (numeros[i] %2==0){
            pares++;
        }
       }
        System.out.println("Cantidad números pares: " + pares);
    }
}
