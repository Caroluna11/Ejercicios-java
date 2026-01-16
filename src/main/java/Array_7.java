public class Array_7 {
    public static void main(String[] args) {
        int [] numero={25,100,255,3,7,6};
        int numeroMayor=0;

        for (int i = 0; i <numero.length ; i++) {
            if (numero[i]>numeroMayor){
                numeroMayor=numero[i];
            }
        }
        System.out.println("El número mayor es:" + numeroMayor);
    }
}
